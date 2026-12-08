package com.newlife.api.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChooseRequest {

    @NotNull(message = "choiceId không được để trống")
    private Long choiceId;
}
