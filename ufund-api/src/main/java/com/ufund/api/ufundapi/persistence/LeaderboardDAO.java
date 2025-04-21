package com.ufund.api.ufundapi.persistence;

import java.io.IOException;

import com.ufund.api.ufundapi.model.UserLogin;

public interface LeaderboardDAO {
    UserLogin[] getUserLogins() throws IOException;

    UserLogin[] getTopContributors() throws IOException;
}
