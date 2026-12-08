package com.newlife.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NextYearResponse {
    private CharacterResponse character;
    private EventDto event;
}
