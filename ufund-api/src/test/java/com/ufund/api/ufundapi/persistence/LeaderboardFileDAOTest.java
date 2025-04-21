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
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Test the Leaderboard File DAO class
 * 
 * @author Team 9
 */
@Tag("Persistence-tier")
public class LeaderboardFileDAOTest {
    private LeaderboardFileDAO leaderboardFileDAO;
    private ObjectMapper mockObjectMapper;
    TreeMap<String, UserLogin> testUsers;

    @BeforeEach
    public void setupLeaderboardFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);

        // Initialize test users
        testUsers = new TreeMap<>();
        testUsers.put("admin", new UserLogin("admin", "12345"));
        testUsers.put("benson", new UserLogin("benson", "hello"));
        testUsers.put("Jimmy", new UserLogin("Jimmy", "lol"));
        testUsers.put("Anthony", new UserLogin("Anthony", "hello"));
        testUsers.put("Boya", new UserLogin("Boya", "lol"));

        testUsers.get("admin").addContribution(100);
        testUsers.get("benson").addContribution(75);
        testUsers.get("Jimmy").addContribution(50);
        testUsers.get("Anthony").addContribution(25);
        testUsers.get("Boya").addContribution(10);

        when(mockObjectMapper.readValue(any(File.class), eq(new TypeReference<TreeMap<String, UserLogin>>() {})))
            .thenReturn(testUsers);

        // Initialize the LeaderboardFileDAO with the mocked ObjectMapper
        leaderboardFileDAO = new LeaderboardFileDAO("doesnt_matter.txt", mockObjectMapper);
    }

    /**@Test
    public void testGetTopContributors() throws IOException {
        testUsers = new TreeMap<String, UserLogin>();
        testUsers.put("admin", new UserLogin("admin", "12345"));
        testUsers.put("benson", new UserLogin("benson", "hello"));
        testUsers.put("Jimmy", new UserLogin("Jimmy", "lol"));
        testUsers.put("Anthony", new UserLogin("Anthony", "hello"));
        testUsers.put("Boya", new UserLogin("Boya", "lol"));

        testUsers.get("admin").addContribution(100);
        testUsers.get("benson").addContribution(75);
        testUsers.get("Jimmy").addContribution(50);
        testUsers.get("Anthony").addContribution(25);
        testUsers.get("Boya").addContribution(10);
        leaderboardFileDAO.cache = testUsers;
        UserLogin[] topContributors = leaderboardFileDAO.getTopContributors();
        
        System.out.println("Top Contributors: ");
        for (UserLogin user : topContributors) {
            if (user != null) {
                System.out.println("Username: " + user.getUsername() + ", Contribution: " + user.getContribution());
            } else {
                System.out.println("Null entry in topContributors");
            }
        }
        
        assertNotNull(topContributors, "Top contributors should not be null");
        assertEquals(5, topContributors.length, "There should be 5 top contributors");

        // Ensure ordering based on contribution descending
        assertEquals(100, topContributors[0].getContribution(), "First contributor's contribution should be 100");
        assertEquals(75, topContributors[1].getContribution(), "Second contributor's contribution should be 75");
        assertEquals(50, topContributors[2].getContribution(), "Third contributor's contribution should be 50");
        assertEquals(30, topContributors[3].getContribution(), "Fourth contributor's contribution should be 30");
        assertEquals(20, topContributors[4].getContribution(), "Fifth contributor's contribution should be 20");
    }*/


}
