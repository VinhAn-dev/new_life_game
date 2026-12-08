package com.newlife.api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(name = "min_age", nullable = false)
    private int minAge;

    @Column(name = "max_age", nullable = false)
    private int maxAge;

    @Column(nullable = false)
    private String category;

    @Column(name = "required_stat")
    private String requiredStat;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id ASC")
    private List<Choice> choices = new ArrayList<>();

    public Event(String title, String description, int minAge, int maxAge, String category, String requiredStat) {
        this.title = title;
        this.description = description;
        this.minAge = minAge;
        this.maxAge = maxAge;
        this.category = category;
        this.requiredStat = requiredStat;
    }

    public void addChoice(Choice choice) {
        choice.setEvent(this);
        this.choices.add(choice);
    }
}
