package com.ufund.api.ufundapi.persistence;
import java.util.List;
import com.ufund.api.ufundapi.model.Question;
import java.io.IOException;

public interface QnADAO {

    // Method to post a new question
    Question postQuestion(String question, String postedBy) throws IOException;

    // Method to retrieve all questions
    Question[] getAllQuestions(String containsText) throws IOException;

    // Method to retrieve a specific question by ID
    Question getQuestionById(int questionId) throws IOException;

    // Method to post an answer to a question
    void postAnswer(int questionId, String answer, String answeredBy) throws IOException;

    // Method to delete a question by ID
    boolean deleteQuestion(int questionId) throws IOException;

    // Method to delete an answer by ID
    void deleteAnswer(int answerId) throws IOException;

    Question[] findQuestions(String containsText);
}