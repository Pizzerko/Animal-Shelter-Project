package com.ufund.api.ufundapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a Question entity with an optional answer.
 * 
 * This class encapsulates the details of a question, including its ID, the question text,
 * the user who posted it, and an optional answer. It provides methods to access and modify
 * these attributes in a controlled manner.
 * 
 * The class is designed to be serialized and deserialized using Jackson annotations.
 * 
 * @author Team 9
 */
public class Question {
    @JsonProperty("id") 
    private int id;

    @JsonProperty("question") 
    private String question;

    @JsonProperty("postedBy") 
    private String postedBy;

    @JsonProperty("answer") 
    private String answer;

    /**
     * Constructs a Question object with the specified ID, question text, and the user who posted it.
     * 
     * @param id The unique identifier for the question.
     * @param question The text of the question.
     * @param postedBy The username of the person who posted the question.
     */
    public Question(@JsonProperty("id") int id, 
                    @JsonProperty("question") String question, 
                    @JsonProperty("postedBy") String postedBy) {
        this.id = id;
        this.question = question;
        this.postedBy = postedBy;
        this.answer = null; // Default to no answer
    }

    /**
     * Gets the unique identifier of the question.
     * 
     * @return The ID of the question.
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the text of the question.
     * 
     * @return The question text.
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Gets the username of the person who posted the question.
     * 
     * @return The username of the poster.
     */
    public String getPostedBy() {
        return postedBy;
    }

    /**
     * Gets the answer to the question, if available.
     * 
     * @return The answer to the question, or null if no answer has been posted.
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Sets the answer to the question.
     * 
     * @param answer The answer to the question.
     */
    public void setAnswer(String answer) {
        this.answer = answer;
    }

    /**
     * Deletes the answer to the question by setting it to null.
     */
    public void deleteAnswer() {
        this.answer = null;
    }
}
