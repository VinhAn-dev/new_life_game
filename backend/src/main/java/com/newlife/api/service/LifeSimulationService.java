package com.newlife.api.service;

import com.newlife.api.dto.*;
import com.newlife.api.entity.Choice;
import com.newlife.api.entity.Event;
import com.newlife.api.entity.GameCharacter;
import com.newlife.api.repository.ChoiceRepository;
import com.newlife.api.repository.EventRepository;
import com.newlife.api.repository.GameCharacterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class LifeSimulationService {

    private static final int INITIAL_AGE = 0;
    private static final long INITIAL_MONEY = 0L;
    private static final int INITIAL_HEALTH = 80;
    private static final int INITIAL_HAPPINESS = 80;
    private static final int MAX_AGE = 90;

    private static final List<String> DEFAULT_NAMES = List.of(
            "Nguyễn Minh Khôi", "Trần Thảo Vy", "Lê Hoàng Nam", "Phạm Gia Hân"
    );

    private final GameCharacterRepository characterRepository;
    private final EventRepository eventRepository;
    private final ChoiceRepository choiceRepository;

    @Transactional
    public CharacterResponse createNewCharacter(CreateCharacterRequest request) {
        GameCharacter character = new GameCharacter();

        String requestedName = request != null ? request.getName() : null;
        String requestedGender = request != null ? request.getGender() : null;

        character.setName(hasText(requestedName) ? requestedName.trim() : pickRandomName());
        character.setGender(hasText(requestedGender)
                ? requestedGender.trim()
                : (ThreadLocalRandom.current().nextBoolean() ? "Nam" : "Nữ"));

        character.setAge(INITIAL_AGE);
        character.setMoney(INITIAL_MONEY);
        character.setHealth(INITIAL_HEALTH);
        character.setHappiness(INITIAL_HAPPINESS);
        character.setIntelligence(ThreadLocalRandom.current().nextInt(50, 76));
        character.setLooks(ThreadLocalRandom.current().nextInt(50, 76));
        character.setAlive(true);

        character.addLifeLog(INITIAL_AGE, "Bạn đã chào đời với tên " + character.getName() + ".");

        GameCharacter saved = characterRepository.save(character);
        return CharacterResponse.fromEntity(saved);
    }

    @Transactional
    public NextYearResponse nextYear(Long characterId) {
        GameCharacter character = findCharacterOrThrow(characterId);

        if (!character.isAlive()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Nhân vật đã qua đời, không thể tiếp tục sang tuổi mới.");
        }
        if (character.getPendingEventId() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Nhân vật đang có sự kiện chưa xử lý. Vui lòng chọn phương án trước.");
        }

        int newAge = character.getAge() + 1;
        character.setAge(newAge);

        List<Event> candidateEvents = eventRepository.findByAgeWithChoices(newAge);
        if (candidateEvents.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Không tìm thấy sự kiện phù hợp cho độ tuổi " + newAge);
        }

        Event selectedEvent = candidateEvents.get(
                ThreadLocalRandom.current().nextInt(candidateEvents.size())
        );

        character.setPendingEventId(selectedEvent.getId());
        GameCharacter saved = characterRepository.save(character);

        return new NextYearResponse(
                CharacterResponse.fromEntity(saved),
                EventDto.fromEntity(selectedEvent)
        );
    }

    @Transactional
    public ChooseResponse choose(Long characterId, ChooseRequest request) {
        GameCharacter character = findCharacterOrThrow(characterId);

        if (!character.isAlive()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Nhân vật đã qua đời, không thể thực hiện lựa chọn.");
        }
        Long pendingEventId = character.getPendingEventId();
        if (pendingEventId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Không có sự kiện đang chờ xử lý. Hãy gọi /next-year trước.");
        }

        Choice choice = choiceRepository.findByIdAndEventId(request.getChoiceId(), pendingEventId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Lựa chọn không hợp lệ hoặc không thuộc sự kiện hiện tại."));

        character.setMoney(character.getMoney() + choice.getMoneyDelta());
        character.setHealth(clampStat(character.getHealth() + choice.getHealthDelta()));
        character.setIntelligence(clampStat(character.getIntelligence() + choice.getIntelligenceDelta()));
        character.setLooks(clampStat(character.getLooks() + choice.getLooksDelta()));
        character.setHappiness(clampStat(character.getHappiness() + choice.getHappinessDelta()));
        character.setPendingEventId(null);

        character.addLifeLog(character.getAge(), choice.getResultLog());

        LifeSummaryDto summary = null;
        if (character.getHealth() <= 0) {
            character.setAlive(false);
            character.setDeathReason("Sức khỏe cạn kiệt");
            character.addLifeLog(character.getAge(),
                    "Bạn đã qua đời ở tuổi " + character.getAge() + " vì sức khỏe suy kiệt.");
            summary = buildSummary(character);
        } else if (character.getAge() >= MAX_AGE) {
            character.setAlive(false);
            character.setDeathReason("Qua đời thanh thản ở tuổi " + character.getAge());
            character.addLifeLog(character.getAge(),
                    "Bạn đã sống trọn vẹn một cuộc đời và qua đời thanh thản ở tuổi " + character.getAge() + ".");
            summary = buildSummary(character);
        }

        GameCharacter saved = characterRepository.save(character);

        return ChooseResponse.builder()
                .character(CharacterResponse.fromEntity(saved))
                .resultLog(choice.getResultLog())
                .gameOver(!saved.isAlive())
                .lifeSummary(summary)
                .build();
    }

    private GameCharacter findCharacterOrThrow(Long characterId) {
        return characterRepository.findById(characterId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Không tìm thấy nhân vật với id = " + characterId));
    }

    private LifeSummaryDto buildSummary(GameCharacter character) {
        return LifeSummaryDto.builder()
                .finalAge(character.getAge())
                .finalMoney(character.getMoney())
                .finalHealth(character.getHealth())
                .finalHappiness(character.getHappiness())
                .deathReason(character.getDeathReason())
                .totalLogs(character.getLifeLogs().size())
                .build();
    }

    private int clampStat(int value) {
        return Math.max(0, Math.min(100, value));
    }

    private String pickRandomName() {
        return DEFAULT_NAMES.get(ThreadLocalRandom.current().nextInt(DEFAULT_NAMES.size()));
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
