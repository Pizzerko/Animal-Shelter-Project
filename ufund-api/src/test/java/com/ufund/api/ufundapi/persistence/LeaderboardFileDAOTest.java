package com.ufund.api.ufundapi.persistence;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.UserLogin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@Tag("Persistence-tier")
public class LeaderboardFileDAOTest {
    private LeaderboardFileDAO leaderboardFileDAO;
    private ObjectMapper mockObjectMapper;
    private UserLogin[] testUsers;

    @BeforeEach
    public void setupLeaderboardFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);

        // Initialize test users
        testUsers = new UserLogin[5];
        testUsers[0] = new UserLogin("admin", "12345");
        testUsers[1] = new UserLogin("benson", "hello");
        testUsers[2] = new UserLogin("jimmy", "lol");
        testUsers[3] = new UserLogin("anthony", "hello");
        testUsers[4] = new UserLogin("boya", "lol");
        testUsers[0].addContribution(100);
        testUsers[1].addContribution(50);
        testUsers[2].addContribution(75);
        testUsers[3].addContribution(30);
        testUsers[4].addContribution(20);

        // Mock ObjectMapper to return a valid TreeMap
        TreeMap<String, UserLogin> mockData = new TreeMap<>(Map.of(
            "admin", testUsers[0],
            "benson", testUsers[1],
            "jimmy", testUsers[2],
            "anthony", testUsers[3],
            "boya", testUsers[4]
        ));

        when(mockObjectMapper.readValue(any(File.class), any(TypeReference.class)))
            .thenReturn(mockData);

        // Initialize the LeaderboardFileDAO with the mocked ObjectMapper
        leaderboardFileDAO = new LeaderboardFileDAO("doesnt_matter.txt", mockObjectMapper);
    }

    @Test
    public void testGetTopContributors() throws IOException {
        UserLogin[] topContributors = leaderboardFileDAO.getTopContributors();

        assertNotNull(topContributors, "Top contributors should not be null");
        assertEquals(5, topContributors.length, "There should be 5 top contributors");

        // Ensure ordering based on contribution descending
        assertEquals(100, topContributors[0].getContribution(), "First contributor's contribution should be 100");
        assertEquals(75, topContributors[1].getContribution(), "Second contributor's contribution should be 75");
        assertEquals(50, topContributors[2].getContribution(), "Third contributor's contribution should be 50");
        assertEquals(30, topContributors[3].getContribution(), "Fourth contributor's contribution should be 30");
        assertEquals(20, topContributors[4].getContribution(), "Fifth contributor's contribution should be 20");
    }

    @Test
    public void testConstructorException() throws IOException {
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);
        doThrow(new IOException())
            .when(mockObjectMapper).readValue(any(File.class), any(TypeReference.class));

        assertThrows(IOException.class, () -> {
            new LeaderboardFileDAO("doesnt_matter.txt", mockObjectMapper);
        });
    }

    @Test
    public void testLoad() throws IOException {
        leaderboardFileDAO.load();
        UserLogin[] topContributors = leaderboardFileDAO.getTopContributors();

        assertNotNull(topContributors, "Top contributors after reload should not be null");
        assertEquals(5, topContributors.length, "There should be 5 top contributors after reload");
    }
}
