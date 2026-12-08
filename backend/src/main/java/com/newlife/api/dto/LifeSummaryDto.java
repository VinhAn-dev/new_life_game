package com.newlife.api.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LifeSummaryDto {
    private int finalAge;
    private long finalMoney;
    private int finalHealth;
    private int finalHappiness;
    private String deathReason;
    private int totalLogs;
}
