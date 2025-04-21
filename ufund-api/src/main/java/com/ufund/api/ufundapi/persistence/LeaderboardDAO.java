package com.ufund.api.ufundapi.persistence;

import java.io.IOException;
import java.util.ArrayList;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.UserLogin;

/**
 * Defines the interface for Leaderboard object persistence
 * 
 * @author Team 9
 */
public interface LeaderboardDAO {
    /**
     * Retrieves all {@linkplain UserLogin users}
     * 
     * @return An array of {@link UserLogin users} objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    UserLogin[] getUserLogins() throws IOException;

    /**
     * Retrieves the top {@linkplain UserLogin users} contributors 
     * 
     * @return An array of {@link UserLogin users} objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    UserLogin[] getTopContributors() throws IOException;
}
