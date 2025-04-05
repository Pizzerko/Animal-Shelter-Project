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

@Component
public class QnAFileDAO implements QnADAO {
    private static final Logger LOG = Logger.getLogger(CupboardFileDAO.class.getName());
    Map<Integer,Question> questions;
    private ObjectMapper objectMapper;
    private static int nextId;
    private String filename; 

    private boolean save() throws IOException {
        Question[] questionArray = getAllQuestions(null);

        // Serializes the Java Objects to JSON objects into the file
        // writeValue will thrown an IOException if there is an issue
        // with the file or reading from the file
        objectMapper.writeValue(new File(filename),questionArray);
        return true;
    }

    private boolean load() throws IOException {
        questions = new TreeMap<>();
        nextId = 0;

        // Deserializes the JSON objects from the file into an array of needs
        // readValue will throw an IOException if there's an issue with the file
        // or reading from the file
        Question[] questionArray = objectMapper.readValue(new File(filename),Question[].class);

        // Add each need to the tree map and keep track of the greatest id
        for (Question question : questionArray) {
            questions.put(question.getId(), question);
            if (question.getId() > nextId)
                nextId = question.getId();
        }
        // Make the next id one greater than the maximum from the file
        ++nextId;
        return true;
    }

    public QnAFileDAO(@Value("${questions.file}") String filename,ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load(); 
    }

    private synchronized static int nextId() {
        int id = nextId;
        ++nextId;
        return id;
    }

    @Override
    public Question postQuestion(String question, String postedBy) throws IOException {
        synchronized(questions) {
            Question newQuestion = new Question(nextId(), question, postedBy);
            questions.put(newQuestion.getId(), newQuestion);
            save();
            return newQuestion;
        }
    }

    private Question[] getQuestionsArray() {
        return getAllQuestions(null);
    }

    @Override
    public Question[] getAllQuestions(String containsText) {
        ArrayList<Question> questionArrayList = new ArrayList<>();

        for(Question question : questions.values()) {
            if(containsText == null || question.getQuestion().contains(containsText)) {
                questionArrayList.add(question);
            }
        }

        Question[] questionArray = new Question[questionArrayList.size()];
        questionArrayList.toArray(questionArray);
        return questionArray;
    }

    @Override
    public Question[] findQuestions(String containsText) { 
        synchronized(questions) {
            return getAllQuestions(containsText);
        }
    }

    @Override
    public Question getQuestionById(int questionId) throws IOException {
        synchronized(questions) {
            if (questions.containsKey(questionId))
                return questions.get(questionId);
            else
                return null;
        }
    }

    @Override
    public void postAnswer(int questionId, String answer) throws IOException {
        synchronized(questions) {
            questions.get(questionId).setAnswer(answer);;
            save();
        }
    }

    @Override
    public boolean deleteQuestion(int questionId) throws IOException {
        synchronized(questions) {
            if (questions.containsKey(questionId)) {
                questions.remove(questionId);
                return save();
            }
            else
                return false;
        }
    }

    @Override
    public boolean deleteAnswer(int questionId) throws IOException {
        synchronized(questions) {
            if (questions.containsKey(questionId)) {
                questions.get(questionId).deleteAnswer();;
                return save();
            }
            else
                return false;
        }
    }
}