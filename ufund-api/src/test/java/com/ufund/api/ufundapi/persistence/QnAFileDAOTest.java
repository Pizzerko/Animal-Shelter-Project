package com.ufund.api.ufundapi.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Test the QnA File DAO class
 * 
 * @author Team 9
 */
@Tag("Persistence-tier")
public class QnAFileDAOTest {

    private QnAFileDAO qnaFileDAO;
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() throws IOException {
        objectMapper = mock(ObjectMapper.class);

        // Create a test file with initial data
        Question[] initialQuestions = {
            new Question(1, "Question1", "User1"),
            new Question(2, "Question2", "User2"),
            new Question(3, "Question3", "User3")
        };
        when(objectMapper
                .readValue(new File("test_questions.txt"), Question[].class))
                .thenReturn(initialQuestions);

        qnaFileDAO = new QnAFileDAO("test_questions.txt", objectMapper);
    }

    @Test
    public void testPostQuestion() throws IOException {
        Question newQuestion = qnaFileDAO.postQuestion("Question4", "User4");

        assertNotNull(newQuestion);
        assertEquals("Question4", newQuestion.getQuestion());
        assertEquals("User4", newQuestion.getPostedBy());

        // Verify the question is saved
        Question[] allQuestions = qnaFileDAO.getAllQuestions(null);
        assertEquals(4, allQuestions.length);
        assertEquals("Question4", allQuestions[3].getQuestion());
    }

    @Test
    public void testGetAllQuestions() {
        Question[] allQuestions = qnaFileDAO.getAllQuestions(null);

        assertEquals(3, allQuestions.length);
        assertEquals("Question1", allQuestions[0].getQuestion());
        assertEquals("Question2", allQuestions[1].getQuestion());
        assertEquals("Question3", allQuestions[2].getQuestion());
    }

    @Test
    public void testFindQuestions() {
        Question[] foundQuestions = qnaFileDAO.findQuestions("Question1");

        assertEquals(1, foundQuestions.length);
        assertEquals("Question1", foundQuestions[0].getQuestion());
    }

    @Test
    public void testGetQuestionById() throws IOException {
        Question question = qnaFileDAO.getQuestionById(1);

        assertNotNull(question);
        assertEquals("Question1", question.getQuestion());
        assertEquals("User1", question.getPostedBy());

        Question nonExistentQuestion = qnaFileDAO.getQuestionById(999);
        assertNull(nonExistentQuestion);
    }

    @Test
    public void testPostAnswer() throws IOException {
        qnaFileDAO.postAnswer(1, "Answer1");

        Question question = qnaFileDAO.getQuestionById(1);
        assertNotNull(question);
        assertEquals("Answer1", question.getAnswer());
    }

    @Test
    public void testDeleteQuestion() throws IOException {
        boolean deleted = qnaFileDAO.deleteQuestion(1);

        assertTrue(deleted);

        Question[] allQuestions = qnaFileDAO.getAllQuestions(null);
        assertEquals(2, allQuestions.length);

        Question deletedQuestion = qnaFileDAO.getQuestionById(1);
        assertNull(deletedQuestion);
    }

    @Test
    public void testDeleteAnswer() throws IOException {
        qnaFileDAO.postAnswer(1, "Answer1");
        boolean deleted = qnaFileDAO.deleteAnswer(1);

        assertTrue(deleted);

        Question question = qnaFileDAO.getQuestionById(1);
        assertNotNull(question);
        assertNull(question.getAnswer());
    }
}
