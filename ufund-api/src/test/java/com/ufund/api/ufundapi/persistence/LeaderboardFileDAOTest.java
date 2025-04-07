package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.UserLogin;

@Tag("Persistence-tier")
public class LeaderboardFileDAOTest {
    LeaderboardFileDAO leaderboardFileDAO;
    UserFileDAO userFileDAO;
    UserLogin user;

    UserLogin[] testUsers;
    ObjectMapper mockObjectMapper;

    @BeforeEach
    public void setupLeaderboardFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);

        testUsers = new UserLogin[3];
        testUsers[0] = new UserLogin("admin", "12345");
        testUsers[1] = new UserLogin("benson", "hello");
        testUsers[2] = new UserLogin("Jimmy", "lol");

        when(mockObjectMapper.readValue(new File("doesnt_matter.txt"), UserLogin[].class))
            .thenReturn(testUsers);
        
        leaderboardFileDAO = new LeaderboardFileDAO("doesnt_matter.txt", mockObjectMapper);
    }

    @Test
    public void test
}
