package com.newlife.api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "characters")
@Getter
@Setter
@NoArgsConstructor
public class GameCharacter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
    private int age;

    @Column(nullable = false)
    private long money;

    @Column(nullable = false)
    private int health;

    @Column(nullable = false)
    private int intelligence;

    @Column(nullable = false)
    private int looks;

    @Column(nullable = false)
    private int happiness;

    @Column(name = "is_alive", nullable = false)
    private boolean alive = true;

    @Column(name = "death_reason")
    private String deathReason;

    @Column(name = "pending_event_id")
    private Long pendingEventId;

    @OneToMany(mappedBy = "character", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id ASC")
    private List<LifeLog> lifeLogs = new ArrayList<>();

    public void addLifeLog(int logAge, String logText) {
        LifeLog log = new LifeLog(this, logAge, logText);
        this.lifeLogs.add(log);
    }
}
