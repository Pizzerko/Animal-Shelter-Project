package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.model.UserLogin;
import com.ufund.api.ufundapi.persistence.LeaderboardDAO;

@RestController
@RequestMapping("/leaderboard")
public class LeaderboardController {
    private static final Logger LOG = Logger.getLogger(LeaderboardController.class.getName());
    private LeaderboardDAO leaderboardDao;

    public LeaderboardController(LeaderboardDAO leaderboardDAO) {
        this.leaderboardDao = leaderboardDAO;
    }

    @GetMapping("")
    public ResponseEntity<UserLogin[]> getTopContributors() throws IOException{
        LOG.info("GET /leaderboard");

        try {
            UserLogin[] topContributors = leaderboardDao.getTopContributors();
            return new ResponseEntity<UserLogin[]>(topContributors, HttpStatus.OK);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}   