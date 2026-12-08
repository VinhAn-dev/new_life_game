package com.newlife.api.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ChooseResponse {
    private CharacterResponse character;
    private String resultLog;
    private boolean gameOver;
    private LifeSummaryDto lifeSummary;
}
