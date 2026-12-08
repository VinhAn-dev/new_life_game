package com.newlife.api.dto;

import com.newlife.api.entity.GameCharacter;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CharacterResponse {
    private Long id;
    private String name;
    private String gender;
    private int age;
    private long money;
    private int health;
    private int intelligence;
    private int looks;
    private int happiness;
    private boolean alive;
    private String deathReason;
    private List<LifeLogDto> lifeLogs;

    public static CharacterResponse fromEntity(GameCharacter character) {
        List<LifeLogDto> logs = character.getLifeLogs().stream()
                .map(LifeLogDto::fromEntity)
                .toList();

        return CharacterResponse.builder()
                .id(character.getId())
                .name(character.getName())
                .gender(character.getGender())
                .age(character.getAge())
                .money(character.getMoney())
                .health(character.getHealth())
                .intelligence(character.getIntelligence())
                .looks(character.getLooks())
                .happiness(character.getHappiness())
                .alive(character.isAlive())
                .deathReason(character.getDeathReason())
                .lifeLogs(logs)
                .build();
    }
}
