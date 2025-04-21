package com.ufund.api.ufundapi.controller;

import com.ufund.api.ufundapi.model.UserLogin;
import com.ufund.api.ufundapi.persistence.LeaderboardDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Test the Leaderboard Controller class
 * 
 * @author Team 9
 */
@Tag("Controller-tier")
public class LeaderboardControllerTest {
    private LeaderboardController leaderboardController;
    private LeaderboardDAO mockLeaderboardDAO;

    /**
     * Before each test, create a new LeaderboardController object and inject
     * a mock LeaderboardDAO.
     */
    @BeforeEach
    public void setupLeaderboardController() {
        mockLeaderboardDAO = mock(LeaderboardDAO.class);
        leaderboardController = new LeaderboardController(mockLeaderboardDAO);
    }

    @Test
    public void testGetTopContributors() throws IOException {
        // Setup
        UserLogin[] topContributors = new UserLogin[3];
        topContributors[0] = new UserLogin("admin", "12345");
        topContributors[1] = new UserLogin("benson", "hello");
        topContributors[2] = new UserLogin("jimmy", "lol");
        topContributors[0].addContribution(100);
        topContributors[1].addContribution(75);
        topContributors[2].addContribution(50);

        when(mockLeaderboardDAO.getTopContributors()).thenReturn(topContributors);

        // Invoke
        ResponseEntity<UserLogin[]> response = leaderboardController.getTopContributors();

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(topContributors, response.getBody());
    }

    @Test
    public void testGetTopContributorsHandleException() throws IOException {
        // Setup
        doThrow(new IOException()).when(mockLeaderboardDAO).getTopContributors();

        // Invoke
        ResponseEntity<UserLogin[]> response = leaderboardController.getTopContributors();

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

}