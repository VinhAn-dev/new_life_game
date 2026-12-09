package com.newlife.app.network.model;

import java.util.List;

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

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public long getMoney() {
        return money;
    }

    public int getHealth() {
        return health;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getLooks() {
        return looks;
    }

    public int getHappiness() {
        return happiness;
    }

    public boolean isAlive() {
        return alive;
    }

    public String getDeathReason() {
        return deathReason;
    }

    public List<LifeLogDto> getLifeLogs() {
        return lifeLogs;
    }
}
