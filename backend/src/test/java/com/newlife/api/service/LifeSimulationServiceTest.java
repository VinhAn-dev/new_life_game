package com.newlife.api.service;

import com.newlife.api.dto.CharacterResponse;
import com.newlife.api.dto.ChooseRequest;
import com.newlife.api.dto.ChooseResponse;
import com.newlife.api.dto.NextYearResponse;
import com.newlife.api.entity.Choice;
import com.newlife.api.entity.Event;
import com.newlife.api.entity.GameCharacter;
import com.newlife.api.repository.ChoiceRepository;
import com.newlife.api.repository.EventRepository;
import com.newlife.api.repository.GameCharacterRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LifeSimulationServiceTest {

    @Mock
    private GameCharacterRepository characterRepository;

    @Mock
    private EventRepository eventRepository;

    @Mock
    private ChoiceRepository choiceRepository;

    @InjectMocks
    private LifeSimulationService lifeSimulationService;

    @Test
    void createNewCharacter_shouldInitializeMvpDefaults() {
        when(characterRepository.save(any(GameCharacter.class))).thenAnswer(invocation -> {
            GameCharacter saved = invocation.getArgument(0);
            saved.setId(1L);
            return saved;
        });

        CharacterResponse response = lifeSimulationService.createNewCharacter(null);

        assertEquals(1L, response.getId());
        assertEquals(0, response.getAge());
        assertEquals(0L, response.getMoney());
        assertEquals(80, response.getHealth());
        assertEquals(80, response.getHappiness());
        assertTrue(response.isAlive());
        assertFalse(response.getLifeLogs().isEmpty());
    }

    @Test
    void nextYear_shouldIncrementAgeAndReturnEventWithTwoChoices() {
        GameCharacter character = new GameCharacter();
        character.setId(1L);
        character.setName("Test");
        character.setGender("Nam");
        character.setAge(0);
        character.setMoney(0);
        character.setHealth(80);
        character.setHappiness(80);
        character.setAlive(true);

        Event event = new Event("Tập đi", "Mô tả", 1, 3, "CHILDHOOD", null);
        event.setId(10L);
        Choice c1 = new Choice("Đi tới", 0, 2, 1, 0, 3, "Log 1");
        c1.setId(101L);
        Choice c2 = new Choice("Ngồi chơi", 0, 0, 2, 0, 2, "Log 2");
        c2.setId(102L);
        event.addChoice(c1);
        event.addChoice(c2);

        when(characterRepository.findById(1L)).thenReturn(Optional.of(character));
        when(eventRepository.findByAgeWithChoices(1)).thenReturn(List.of(event));
        when(characterRepository.save(any(GameCharacter.class))).thenAnswer(inv -> inv.getArgument(0));

        NextYearResponse response = lifeSimulationService.nextYear(1L);

        assertEquals(1, response.getCharacter().getAge());
        assertEquals(10L, response.getEvent().getId());
        assertEquals(2, response.getEvent().getChoices().size());
    }

    @Test
    void choose_shouldEndLifeWhenHealthDropsToZeroOrBelow() {
        GameCharacter character = new GameCharacter();
        character.setId(1L);
        character.setName("Test");
        character.setGender("Nam");
        character.setAge(25);
        character.setMoney(1000);
        character.setHealth(10);
        character.setIntelligence(60);
        character.setLooks(60);
        character.setHappiness(50);
        character.setAlive(true);
        character.setPendingEventId(10L);

        Choice fatalChoice = new Choice("Làm việc quá sức", 5000, -15, 0, 0, -10, "Bạn kiệt sức.");
        fatalChoice.setId(201L);

        ChooseRequest request = new ChooseRequest();
        request.setChoiceId(201L);

        when(characterRepository.findById(1L)).thenReturn(Optional.of(character));
        when(choiceRepository.findByIdAndEventId(201L, 10L)).thenReturn(Optional.of(fatalChoice));
        when(characterRepository.save(any(GameCharacter.class))).thenAnswer(inv -> inv.getArgument(0));

        ChooseResponse response = lifeSimulationService.choose(1L, request);

        assertTrue(response.isGameOver());
        assertFalse(response.getCharacter().isAlive());
        assertEquals(0, response.getCharacter().getHealth());
        assertNotNull(response.getLifeSummary());
        assertEquals("Sức khỏe cạn kiệt", response.getLifeSummary().getDeathReason());
    }

    @Test
    void choose_shouldEndLifeWhenAgeReachesNinety() {
        GameCharacter character = new GameCharacter();
        character.setId(1L);
        character.setName("Test");
        character.setGender("Nữ");
        character.setAge(90);
        character.setMoney(50000);
        character.setHealth(40);
        character.setIntelligence(70);
        character.setLooks(50);
        character.setHappiness(75);
        character.setAlive(true);
        character.setPendingEventId(15L);

        Choice calmChoice = new Choice("Nghỉ ngơi", -1000, 2, 0, 0, 5, "Một năm bình yên.");
        calmChoice.setId(301L);

        ChooseRequest request = new ChooseRequest();
        request.setChoiceId(301L);

        when(characterRepository.findById(1L)).thenReturn(Optional.of(character));
        when(choiceRepository.findByIdAndEventId(301L, 15L)).thenReturn(Optional.of(calmChoice));
        when(characterRepository.save(any(GameCharacter.class))).thenAnswer(inv -> inv.getArgument(0));

        ChooseResponse response = lifeSimulationService.choose(1L, request);

        assertTrue(response.isGameOver());
        assertFalse(response.getCharacter().isAlive());
        assertEquals(90, response.getCharacter().getAge());
        assertNotNull(response.getLifeSummary());
    }
}
