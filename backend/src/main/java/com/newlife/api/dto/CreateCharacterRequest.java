package com.newlife.api.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCharacterRequest {
    private String name;
    private String gender;
}
