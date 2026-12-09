package com.newlife.app.network.model;

public class CreateCharacterRequest {
    private String name;
    private String gender;

    public CreateCharacterRequest() {
    }

    public CreateCharacterRequest(String name, String gender) {
        this.name = name;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
