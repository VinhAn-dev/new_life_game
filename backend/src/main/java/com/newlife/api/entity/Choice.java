package com.newlife.api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "choices")
@Getter
@Setter
@NoArgsConstructor
public class Choice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Column(name = "choice_text", nullable = false)
    private String choiceText;

    @Column(name = "money_delta", nullable = false)
    private long moneyDelta;

    @Column(name = "health_delta", nullable = false)
    private int healthDelta;

    @Column(name = "intelligence_delta", nullable = false)
    private int intelligenceDelta;

    @Column(name = "looks_delta", nullable = false)
    private int looksDelta;

    @Column(name = "happiness_delta", nullable = false)
    private int happinessDelta;

    @Column(name = "result_log", columnDefinition = "TEXT", nullable = false)
    private String resultLog;

    public Choice(
            String choiceText,
            long moneyDelta,
            int healthDelta,
            int intelligenceDelta,
            int looksDelta,
            int happinessDelta,
            String resultLog
    ) {
        this.choiceText = choiceText;
        this.moneyDelta = moneyDelta;
        this.healthDelta = healthDelta;
        this.intelligenceDelta = intelligenceDelta;
        this.looksDelta = looksDelta;
        this.happinessDelta = happinessDelta;
        this.resultLog = resultLog;
    }
}
