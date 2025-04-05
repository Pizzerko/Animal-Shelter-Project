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

@RestController
@RequestMapping("questions")
public class QnAController {
    private static final Logger LOG = Logger.getLogger(QnAController.class.getName());
    private QnADAO QnADAO;

    public QnAController(QnADAO QnADAO) {
        this.QnADAO = QnADAO;
    }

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
