package com.ufund.api.ufundapi.controller;

import com.ufund.api.ufundapi.model.Question;
import com.ufund.api.ufundapi.persistence.QnADAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Test the QnA Controller class
 * 
 * @author Team 9
 */
@Tag("Controller-tier")
public class QnAControllerTest {

    private QnAController qnaController;
    private QnADAO mockQnADAO;

    @BeforeEach
    public void setUp() {
        mockQnADAO = mock(QnADAO.class);
        qnaController = new QnAController(mockQnADAO);
    }

    @Test
    public void testGetQuestion_Success() throws IOException {
        Question mockQuestion = new Question(1, "Question1", "User1");
        when(mockQnADAO.getQuestionById(1)).thenReturn(mockQuestion);

        ResponseEntity<Question> response = qnaController.getQuestion(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Question1", response.getBody().getQuestion());
    }

    @Test
    public void testGetQuestion_NotFound() throws IOException {
        when(mockQnADAO.getQuestionById(1)).thenReturn(null);

        ResponseEntity<Question> response = qnaController.getQuestion(1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testGetQuestion_InternalServerError() throws IOException {
        when(mockQnADAO.getQuestionById(1)).thenThrow(new IOException("Database error"));

        ResponseEntity<Question> response = qnaController.getQuestion(1);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testGetQuestions_Success() throws IOException {
        Question[] mockQuestions = {
            new Question(1, "Question1", "User1"),
            new Question(2, "Question2", "User2")
        };
        when(mockQnADAO.getAllQuestions(null)).thenReturn(mockQuestions);

        ResponseEntity<Question[]> response = qnaController.getQuestions();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().length);
    }

    @Test
    public void testGetQuestions_InternalServerError() throws IOException {
        when(mockQnADAO.getAllQuestions(null)).thenThrow(new IOException("Database error"));

        ResponseEntity<Question[]> response = qnaController.getQuestions();

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testCreateQuestion_Success() throws IOException {
        Question mockQuestion = new Question(1, "Question1", "User1");
        when(mockQnADAO.findQuestions("Question1")).thenReturn(new Question[0]);
        when(mockQnADAO.postQuestion("Question1", "User1")).thenReturn(mockQuestion);

        ResponseEntity<Question> response = qnaController.createQuestion(mockQuestion);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Question1", response.getBody().getQuestion());
    }

    @Test
    public void testCreateQuestion_Conflict() throws IOException {
        Question mockQuestion = new Question(1, "Question1", "User1");
        when(mockQnADAO.findQuestions("Question1")).thenReturn(new Question[] { mockQuestion });

        ResponseEntity<Question> response = qnaController.createQuestion(mockQuestion);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testCreateQuestion_InternalServerError() throws IOException {
        Question mockQuestion = new Question(1, "Question1", "User1");

        // Simulate an internal server error by mocking the postQuestion method to throw an IOException
        when(mockQnADAO.findQuestions("Question1")).thenReturn(new Question[0]);
        when(mockQnADAO.postQuestion("Question1", "User1")).thenThrow(new IOException("Database error"));

        ResponseEntity<Question> response = qnaController.createQuestion(mockQuestion);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testDeleteQuestion_Success() throws IOException {
        when(mockQnADAO.deleteQuestion(1)).thenReturn(true);

        ResponseEntity<Question> response = qnaController.deleteQuestion(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testDeleteQuestion_NotFound() throws IOException {
        when(mockQnADAO.deleteQuestion(1)).thenReturn(false);

        ResponseEntity<Question> response = qnaController.deleteQuestion(1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testDeleteQuestion_InternalServerError() throws IOException {
        when(mockQnADAO.deleteQuestion(1)).thenThrow(new IOException("Database error"));

        ResponseEntity<Question> response = qnaController.deleteQuestion(1);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testUpdateQuestionWithAnswer_Success() throws IOException {
        Question mockQuestion = new Question(1, "Question1", "User1");
        when(mockQnADAO.getQuestionById(1)).thenReturn(mockQuestion);

        ResponseEntity<Question> response = qnaController.updateQuestionWithAnswer(1, "Answer1");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Answer1", response.getBody().getAnswer());
    }

    @Test
    public void testUpdateQuestionWithAnswer_NotFound() throws IOException {
        when(mockQnADAO.getQuestionById(1)).thenReturn(null);

        ResponseEntity<Question> response = qnaController.updateQuestionWithAnswer(1, "Answer1");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testUpdateQuestionWithAnswer_InternalServerError() throws IOException {
        when(mockQnADAO.getQuestionById(1)).thenThrow(new IOException("Database error"));

        ResponseEntity<Question> response = qnaController.updateQuestionWithAnswer(1, "Answer1");

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testDeleteAnswer_Success() throws IOException {
        Question mockQuestion = new Question(1, "Question1", "User1");
        mockQuestion.setAnswer("Answer1");
        when(mockQnADAO.getQuestionById(1)).thenReturn(mockQuestion);

        ResponseEntity<Question> response = qnaController.deleteAnswer(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNull(response.getBody().getAnswer());
    }

    @Test
    public void testDeleteAnswer_NotFound() throws IOException {
        when(mockQnADAO.getQuestionById(1)).thenReturn(null);

        ResponseEntity<Question> response = qnaController.deleteAnswer(1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testDeleteAnswer_InternalServerError() throws IOException {
        when(mockQnADAO.getQuestionById(1)).thenThrow(new IOException("Database error"));

        ResponseEntity<Question> response = qnaController.deleteAnswer(1);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }
}
