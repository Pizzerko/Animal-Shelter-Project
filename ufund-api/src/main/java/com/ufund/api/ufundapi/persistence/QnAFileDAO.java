package com.ufund.api.ufundapi.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.Question;
import java.io.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Implements the functionality for JSON file-based persistence for Questions and Answers.
 * 
 * This class provides methods to manage questions and their associated answers, including
 * creating, retrieving, updating, and deleting questions and answers. It uses a JSON file
 * for persistence and ensures thread safety for operations involving shared resources.
 * 
 * The class is designed to be used as a Spring component, with a single instance managed
 * by the Spring container.
 * 
 * @author Team 9
 */
@Component
public class QnAFileDAO implements QnADAO {
    private static final Logger LOG = Logger.getLogger(QnAFileDAO.class.getName());
    private Map<Integer, Question> questions;
    private ObjectMapper objectMapper;
    private static int nextId;
    private String filename;

    /**
     * Constructs a QnAFileDAO object with the specified filename and ObjectMapper.
     * 
     * @param filename The name of the file used for persistence.
     * @param objectMapper The ObjectMapper used for JSON serialization and deserialization.
     * @throws IOException If there is an issue loading the data from the file.
     */
    public QnAFileDAO(@Value("${questions.file}") String filename, ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load();
    }

    /**
     * Generates the next unique ID for a new Question.
     * 
     * @return The next unique ID.
     */
    private synchronized static int nextId() {
        int id = nextId;
        ++nextId;
        return id;
    }

    /**
     * Posts a new question to the system.
     * 
     * @param question The text of the question.
     * @param postedBy The username of the person who posted the question.
     * @return The newly created Question object.
     * @throws IOException If there is an issue saving the question to the file.
     */
    @Override
    public Question postQuestion(String question, String postedBy) throws IOException {
        synchronized (questions) {
            Question newQuestion = new Question(nextId(), question, postedBy);
            questions.put(newQuestion.getId(), newQuestion);
            save();
            return newQuestion;
        }
    }

    /**
     * Retrieves all questions as an array.
     * 
     * @return An array of all questions.
     */
    private Question[] getQuestionsArray() {
        return getAllQuestions(null);
    }

    /**
     * Retrieves all questions, optionally filtering by a search string.
     * 
     * @param containsText The text to filter questions by (case-insensitive). If null, all questions are returned.
     * @return An array of questions matching the filter criteria.
     */
    @Override
    public Question[] getAllQuestions(String containsText) {
        ArrayList<Question> questionArrayList = new ArrayList<>();

        for (Question question : questions.values()) {
            if (containsText == null || question.getQuestion().contains(containsText)) {
                questionArrayList.add(question);
            }
        }

        Question[] questionArray = new Question[questionArrayList.size()];
        questionArrayList.toArray(questionArray);
        return questionArray;
    }

    /**
     * Deletes a question by its ID.
     * 
     * @param questionId The ID of the question to delete.
     * @return True if the question was successfully deleted, false otherwise.
     * @throws IOException If there is an issue saving the changes to the file.
     */
    @Override
    public boolean deleteQuestion(int questionId) throws IOException {
        synchronized (questions) {
            if (questions.containsKey(questionId)) {
                questions.remove(questionId);
                return save();
            } else {
                return false;
            }
        }
    }

    /**
     * Deletes the answer to a question by its ID.
     * 
     * @param questionId The ID of the question whose answer is to be deleted.
     * @return True if the answer was successfully deleted, false otherwise.
     * @throws IOException If there is an issue saving the changes to the file.
     */
    @Override
    public boolean deleteAnswer(int questionId) throws IOException {
        synchronized (questions) {
            if (questions.containsKey(questionId)) {
                questions.get(questionId).deleteAnswer();
                return save();
            } else {
                return false;
            }
        }
    }

    /**
     * Saves the current state of questions to the JSON file.
     * 
     * @return True if the save operation was successful.
     * @throws IOException If there is an issue writing to the file.
     */
    private boolean save() throws IOException {
        Question[] questionArray = getQuestionsArray();
        objectMapper.writeValue(new File(filename), questionArray);
        return true;
    }

    /**
     * Loads questions from the JSON file into memory.
     * 
     * @return True if the load operation was successful.
     * @throws IOException If there is an issue reading from the file.
     */
    private boolean load() throws IOException {
        questions = new TreeMap<>();
        nextId = 0;

        Question[] questionArray = objectMapper.readValue(new File(filename), Question[].class);

        for (Question question : questionArray) {
            questions.put(question.getId(), question);
            if (question.getId() > nextId) {
                nextId = question.getId();
            }
        }
        ++nextId;
        return true;
    }

    @Override
    public Question getQuestionById(int questionId) throws IOException {
        synchronized (questions) {
            if (questions.containsKey(questionId)) {
                return questions.get(questionId);
            } else {
                return null;
            }
        }
    }

    @Override
    public void postAnswer(int questionId, String answer) throws IOException {
        synchronized (questions) {
            questions.get(questionId).setAnswer(answer);
            save();
        }
    }

    @Override
    public Question[] findQuestions(String containsText) {
        synchronized (questions) {
            return getAllQuestions(containsText);
        }
    }
}