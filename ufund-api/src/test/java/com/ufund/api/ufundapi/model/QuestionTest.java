package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * The unit test suite for the Question class
 * 
 * @author Team 9
 */
@Tag("Model-tier")
public class QuestionTest {
    Question[] questions = new Question[3];
    
    @BeforeEach
    public void setUp() {
        questions[0] = new Question(1, "Test Question 1?", "User1");
        questions[1] = new Question(2, "Test Question 2?", "User2");
        questions[2] = new Question(3, "Test Question 3?", "User3");
    }

    @Test
    public void testCtor() {
        int expected_id1 = 1;
        String expected_question1 = "Test Question 1?";
        String expected_postedBy1 = "User1";
        assertEquals(expected_id1, questions[0].getId());
        assertEquals(expected_question1,questions[0].getQuestion());
        assertEquals(expected_postedBy1,questions[0].getPostedBy());

        int expected_id2 = 2;
        String expected_question2 = "Test Question 2?";
        String expected_postedBy2 = "User2";
        assertEquals(expected_id2, questions[1].getId());
        assertEquals(expected_question2, questions[1].getQuestion());
        assertEquals(expected_postedBy2, questions[1].getPostedBy());

        int expected_id3 = 3;
        String expected_question3 = "Test Question 3?";
        String expected_postedBy3 = "User3";
        assertEquals(expected_id3, questions[2].getId());
        assertEquals(expected_question3, questions[2].getQuestion());
        assertEquals(expected_postedBy3, questions[2].getPostedBy());
    }

    @Test
    public void testGetID() {
        int id1 = questions[0].getId();
        assertEquals(id1, 1);

        int id2 = questions[1].getId();
        assertEquals(id2, 2);

        int id3 = questions[2].getId();
        assertEquals(id3, 3);
    }

    @Test
    public void testGetQuestion() {
        String question1 = questions[0].getQuestion();
        assertEquals(question1, "Test Question 1?");

        String question2 = questions[1].getQuestion();
        assertEquals(question2, "Test Question 2?");

        String question3 = questions[2].getQuestion();
        assertEquals(question3, "Test Question 3?");
    }

    @Test
    public void testGetPostedBy() {
        String postedBy1 = questions[0].getPostedBy();
        assertEquals(postedBy1, "User1");

        String postedBy2 = questions[1].getPostedBy();
        assertEquals(postedBy2, "User2");

        String postedBy3 = questions[2].getPostedBy();
        assertEquals(postedBy3, "User3");
    }

    @Test
    public void testGetAnswer() {
        String answer1 = questions[0].getAnswer();
        assertEquals(answer1, null);

        String answer2 = questions[1].getAnswer();
        assertEquals(answer2, null);

        String answer3 = questions[2].getAnswer();
        assertEquals(answer3, null);
    }

    @Test
    public void testSetAnswer() {
        questions[0].setAnswer("Answer 1");
        assertEquals(questions[0].getAnswer(), "Answer 1");

        questions[1].setAnswer("Answer 2");
        assertEquals(questions[1].getAnswer(), "Answer 2");

        questions[2].setAnswer("Answer 3");
        assertEquals(questions[2].getAnswer(), "Answer 3");
    }

    @Test
    public void testDeleteAnswer() {
        questions[0].setAnswer("Answer 1");
        questions[0].deleteAnswer();
        assertEquals(questions[0].getAnswer(), null);

        questions[1].setAnswer("Answer 2");
        questions[1].deleteAnswer();
        assertEquals(questions[1].getAnswer(), null);

        questions[2].setAnswer("Answer 3");
        questions[2].deleteAnswer();
        assertEquals(questions[2].getAnswer(), null);
    }
}
