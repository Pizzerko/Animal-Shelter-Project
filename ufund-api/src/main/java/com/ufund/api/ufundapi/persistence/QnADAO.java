package com.ufund.api.ufundapi.persistence;
import java.util.List;
import com.ufund.api.ufundapi.model.Question;

public interface QnADAO {

    // Method to post a new question
    void postQuestion(String question, String postedBy);

    // Method to retrieve all questions
    List<Question> getAllQuestions();

    // Method to retrieve a specific question by ID
    Question getQuestionById(int questionId);

    // Method to post an answer to a question
    void postAnswer(int questionId, String answer, String answeredBy);

    // Method to delete a question by ID
    void deleteQuestion(int questionId);

    // Method to delete an answer by ID
    void deleteAnswer(int answerId);
}