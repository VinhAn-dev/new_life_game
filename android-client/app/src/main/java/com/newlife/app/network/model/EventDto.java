package com.newlife.app.network.model;

import java.util.List;

public class EventDto {
    private Long id;
    private String title;
    private String description;
    private String category;
    private List<ChoiceDto> choices;

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public List<ChoiceDto> getChoices() {
        return choices;
    }
}
