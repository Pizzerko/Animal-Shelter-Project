package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.Question;
import com.ufund.api.ufundapi.persistence.CupboardDAO;
import com.ufund.api.ufundapi.persistence.QnADAO;

/**
 * REST Controller for managing Questions and Answers (QnA).
 * 
 * This controller provides endpoints for creating, retrieving, updating, and deleting
 * questions and their associated answers. It acts as an intermediary between the front-end
 * and the persistence layer, delegating operations to the `QnADAO`.
 * 
 * The controller is annotated with `@RestController` and `@RequestMapping`
 * to define it as a Spring REST controller and map requests to the `questions` endpoint.
 * 
 * @author Team 9
 */
@RestController
@RequestMapping("questions")
public class QnAController {
    private static final Logger LOG = Logger.getLogger(QnAController.class.getName());
    private QnADAO QnADAO;

    /**
     * Constructs a QnAController with the specified QnADAO.
     * 
     * @param QnADAO The DAO used for QnA-related operations.
     */
    public QnAController(QnADAO QnADAO) {
        this.QnADAO = QnADAO;
    }

    /**
     * Retrieves the question with the specified id.
     * 
     * @return A ResponseEntity containing an array of `Question` objects and an HTTP 200 (OK) status,
     *         or an HTTP 500 (Internal Server Error) status if an error occurs.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestion(@PathVariable int id) {

        try {
            Question question = QnADAO.getQuestionById(id);
            if (question != null)
                return new ResponseEntity<Question>(question,HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Retrieves all questions.
     * 
     * @return A ResponseEntity containing an array of `Question` objects and an HTTP 200 (OK) status,
     *         or an HTTP 500 (Internal Server Error) status if an error occurs.
     */
    @GetMapping("")
    public ResponseEntity<Question[]> getQuestions() {

        try {
            Question[] questions = QnADAO.getAllQuestions(null);
            return new ResponseEntity<Question[]>(questions,HttpStatus.OK);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Creates a new question.
     * 
     * @param question The `Question` object to create.
     * @return A ResponseEntity containing the created `Question` object and an HTTP 201 (Created) status,
     *         or an HTTP 500 (Internal Server Error) status if an error occurs.
     */
    @PostMapping("")
    public ResponseEntity<Question> createQuestion(@RequestBody Question question) {

        try {
           Question[] questions = QnADAO.findQuestions(question.getQuestion());
           if(questions.length != 0) {
               return new ResponseEntity<>(HttpStatus.CONFLICT);
           }
           Question newQuestion = QnADAO.postQuestion(question.getQuestion(), question.getPostedBy());
           return new ResponseEntity<Question>(newQuestion, HttpStatus.CREATED);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Deletes a specific question by its ID.
     * 
     * @param id The ID of the question to delete.
     * @return A ResponseEntity with an HTTP 200 (OK) status if the question is successfully deleted,
     *         an HTTP 404 (Not Found) status if the question does not exist,
     *         or an HTTP 500 (Internal Server Error) status if an error occurs.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Question> deleteQuestion(@PathVariable int id) {

        try {
            if (QnADAO.deleteQuestion(id))
                return new ResponseEntity<>(HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Updates a question with an answer.
     * 
     * @param id The ID of the question to update.
     * @param answer The answer to associate with the question.
     * @return A ResponseEntity containing the updated `Question` object and an HTTP 200 (OK) status,
     *         an HTTP 404 (Not Found) status if the question does not exist,
     *         or an HTTP 500 (Internal Server Error) status if an error occurs.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Question> updateQuestionWithAnswer(@PathVariable int id, @RequestBody String answer) {
        try {
            Question question = QnADAO.getQuestionById(id);
            if (question == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            question.setAnswer(answer);
            QnADAO.postAnswer(id, answer);

            return new ResponseEntity<>(question, HttpStatus.OK);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Deletes the answer for a specific question.
     * 
     * @param id The ID of the question whose answer is to be deleted.
     * @return A ResponseEntity containing the updated `Question` object and an HTTP 200 (OK) status,
     *         an HTTP 404 (Not Found) status if the question does not exist,
     *         or an HTTP 500 (Internal Server Error) status if an error occurs.
     */
    @DeleteMapping("/{id}/answer")
    public ResponseEntity<Question> deleteAnswer(@PathVariable int id) {
        try {
            Question question = QnADAO.getQuestionById(id);
            if (question == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            question.deleteAnswer();
            QnADAO.postAnswer(id, null);

            return new ResponseEntity<>(question, HttpStatus.OK);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
