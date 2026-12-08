package com.newlife.api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "life_logs")
@Getter
@Setter
@NoArgsConstructor
public class LifeLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "character_id", nullable = false)
    private GameCharacter character;

    @Column(nullable = false)
    private int age;

    @Column(name = "log_text", columnDefinition = "TEXT", nullable = false)
    private String logText;

    public LifeLog(GameCharacter character, int age, String logText) {
        this.character = character;
        this.age = age;
        this.logText = logText;
    }
}
