package com.ufund.api.ufundapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Question {
    static final String STRING_FORMAT = "Questions [id=%d, question=%s]";

    @JsonProperty("id") private int id;
    @JsonProperty("question") private String question;
    @JsonProperty("answer") private String answer;
    

    public Question(@JsonProperty("id") int id, @JsonProperty("question") String question) {
        this.id = id;
        this.question = question;
        this.answer = null;
    }

    public int getId() {
        return id;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }
}
