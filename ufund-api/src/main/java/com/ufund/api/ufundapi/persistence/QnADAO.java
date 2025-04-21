package com.ufund.api.ufundapi.persistence;
import java.util.List;
import com.ufund.api.ufundapi.model.Question;
import java.io.IOException;

/**
 * Defines the interface for Question and Answer persistence.
 * 
 * This interface provides the contract for managing questions and their associated answers,
 * including creating, retrieving, updating, and deleting questions and answers. It is intended
 * to be implemented by classes that handle the persistence of questions and answers, such as
 * `QnAFileDAO`.
 * 
 * By defining this interface, the application adheres to the Dependency Inversion Principle,
 * allowing higher-level modules to depend on abstractions rather than concrete implementations.
 * 
 * @author Team 9
 */
public interface QnADAO {

    // Method to post a new question
    Question postQuestion(String question, String postedBy) throws IOException;

    // Method to retrieve all questions
    Question[] getAllQuestions(String containsText) throws IOException;

    // Method to retrieve a specific question by ID
    Question getQuestionById(int questionId) throws IOException;

    /**
     * Posts an answer to a specific question.
     * 
     * @param questionId The ID of the question to which the answer is being posted.
     * @param answer The text of the answer.
     * @throws IOException If there is an issue saving the answer to the persistence layer.
     */
    void postAnswer(int questionId, String answer) throws IOException;

    /**
     * Deletes a question by its ID.
     * 
     * @param questionId The ID of the question to delete.
     * @return True if the question was successfully deleted, false otherwise.
     * @throws IOException If there is an issue deleting the question from the persistence layer.
     */
    boolean deleteQuestion(int questionId) throws IOException;

    /**
     * Deletes the answer to a specific question by its ID.
     * 
     * @param questionId The ID of the question whose answer is to be deleted.
     * @return True if the answer was successfully deleted, false otherwise.
     * @throws IOException If there is an issue deleting the answer from the persistence layer.
     */
    boolean deleteAnswer(int questionId) throws IOException;

    /**
     * Finds questions that contain the specified text.
     * 
     * @param containsText The text to search for in the questions (case-insensitive).
     * @return An array of questions that match the search criteria.
     */
    Question[] findQuestions(String containsText);
}