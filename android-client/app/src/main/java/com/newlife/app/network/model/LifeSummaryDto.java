package com.newlife.app.network.model;

public class LifeSummaryDto {
    private int finalAge;
    private long finalMoney;
    private int finalHealth;
    private int finalHappiness;
    private String deathReason;
    private int totalLogs;

    public int getFinalAge() {
        return finalAge;
    }

    public long getFinalMoney() {
        return finalMoney;
    }

    public int getFinalHealth() {
        return finalHealth;
    }

    public int getFinalHappiness() {
        return finalHappiness;
    }

    public String getDeathReason() {
        return deathReason;
    }

    public int getTotalLogs() {
        return totalLogs;
    }
}
