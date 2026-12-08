package com.newlife.api.dto;

import com.newlife.api.entity.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class EventDto {
    private Long id;
    private String title;
    private String description;
    private String category;
    private List<ChoiceDto> choices;

    public static EventDto fromEntity(Event event) {
        List<ChoiceDto> choiceDtos = event.getChoices().stream()
                .limit(2)
                .map(ChoiceDto::fromEntity)
                .toList();

        return new EventDto(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getCategory(),
                choiceDtos
        );
    }
}
