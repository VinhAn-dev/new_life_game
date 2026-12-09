package com.newlife.app.network.model;

public class ChooseRequest {
    private Long choiceId;

    public ChooseRequest(Long choiceId) {
        this.choiceId = choiceId;
    }

    public Long getChoiceId() {
        return choiceId;
    }

    public void setChoiceId(Long choiceId) {
        this.choiceId = choiceId;
    }
}
