package com.newlife.app.network.model;

public class ChooseResponse {
    private CharacterResponse character;
    private String resultLog;
    private boolean gameOver;
    private LifeSummaryDto lifeSummary;

    public CharacterResponse getCharacter() {
        return character;
    }

    public String getResultLog() {
        return resultLog;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public LifeSummaryDto getLifeSummary() {
        return lifeSummary;
    }
}
