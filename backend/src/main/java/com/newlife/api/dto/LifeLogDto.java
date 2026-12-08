package com.newlife.api.dto;

import com.newlife.api.entity.LifeLog;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LifeLogDto {
    private Long id;
    private int age;
    private String logText;

    public static LifeLogDto fromEntity(LifeLog log) {
        return new LifeLogDto(log.getId(), log.getAge(), log.getLogText());
    }
}
