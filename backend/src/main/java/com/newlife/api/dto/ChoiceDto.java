package com.newlife.api.dto;

import com.newlife.api.entity.Choice;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ChoiceDto {
    private Long id;
    private String choiceText;

    public static ChoiceDto fromEntity(Choice choice) {
        return new ChoiceDto(choice.getId(), choice.getChoiceText());
    }
}
