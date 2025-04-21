package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.model.UserLogin;
import com.ufund.api.ufundapi.persistence.LeaderboardDAO;

/**
 * REST Controller for managing leaderboard-related operations.
 * 
 * This controller provides endpoints for retrieving the top contributors
 * from the leaderboard. It acts as an intermediary between the front-end
 * and the persistence layer, delegating operations to the `LeaderboardDAO`.
 * 
 * The controller is annotated with `@RestController` and `@RequestMapping`
 * to define it as a Spring REST controller and map requests to the `/leaderboard` endpoint.
 * 
 * @author Team 9
 */
@RestController
@RequestMapping("/leaderboard")
public class LeaderboardController {
    private static final Logger LOG = Logger.getLogger(LeaderboardController.class.getName());
    private LeaderboardDAO leaderboardDao;

    /**
     * Constructs a LeaderboardController with the specified LeaderboardDAO.
     * 
     * @param leaderboardDAO The DAO used for leaderboard-related operations.
     */
    public LeaderboardController(LeaderboardDAO leaderboardDAO) {
        this.leaderboardDao = leaderboardDAO;
    }

    /**
     * Handles GET requests to retrieve the top contributors from the leaderboard.
     * 
     * This method retrieves the top contributors by delegating the operation to
     * the `LeaderboardDAO`. If successful, it returns the contributors with an
     * HTTP 200 (OK) status. If an error occurs, it logs the error and returns
     * an HTTP 500 (Internal Server Error) status.
     * 
     * @return A ResponseEntity containing an array of `UserLogin` objects representing
     *         the top contributors, or an HTTP 500 status if an error occurs.
     * @throws IOException If there is an issue retrieving the top contributors.
     */
    @GetMapping("")
    public ResponseEntity<UserLogin[]> getTopContributors() throws IOException {
        LOG.info("GET /leaderboard");

        try {
            UserLogin[] topContributors = leaderboardDao.getTopContributors();
            return new ResponseEntity<UserLogin[]>(topContributors, HttpStatus.OK);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}