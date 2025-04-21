package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import java.io.File;
import java.io.IOException;
import java.util.TreeMap;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.ufund.api.ufundapi.model.UserLogin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Test the User File DAO class
 * 
 * @author Team 9
 */
@Tag("Persistence-tier")
public class UserFileDAOTest {
    private UserFileDAO userFileDAO;
    ObjectMapper mockObjectMapper;
    TreeMap<String, UserLogin> testUsers;

    @BeforeEach
    public void setupUserFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);

        // Create test users
        testUsers = new TreeMap<>();
        testUsers.put("admin", new UserLogin("admin", "12345"));
        testUsers.put("benson", new UserLogin("benson", "hello"));
        testUsers.put("Jimmy", new UserLogin("Jimmy", "lol"));

        // Mock the ObjectMapper to return the test users when reading the file
        when(mockObjectMapper.readValue(any(File.class), eq(new TypeReference<TreeMap<String, UserLogin>>() {})))
            .thenReturn(testUsers);

        // Instantiate the UserFileDAO with the mocked ObjectMapper
        userFileDAO = new UserFileDAO("doesnt_matter.txt", mockObjectMapper);
    }

    @Test
    public void testLogInCreatesUser() throws IOException {
        UserLogin user = userFileDAO.logIn("benson", "hello");
        
        assertNotNull(user);
        assertTrue(user.isLoggedIn());
        assertEquals("benson", user.getUsername());
        assertEquals("hello", user.getPassword());
    }

    @Test
    public void testLogInCorrectPass() throws IOException {
        userFileDAO.createUser("benson", "hello");
        UserLogin user1 = userFileDAO.logIn("benson", "hello");
        assertNotNull(user1);
        assertTrue(user1.isLoggedIn());
        assertEquals("benson", user1.getUsername());
        assertEquals("hello", user1.getPassword());
    }


    @Test
    public void testLogInFail() throws IOException {
        UserLogin user = userFileDAO.logIn("jimmy", "");
        assertNull(user);
    }

    @Test
    public void testLogInFail2() throws IOException {
        userFileDAO.createUser("benson", "hello");
        UserLogin user1 = userFileDAO.logIn("benson", "wrongpassword");
        assertNull(user1);
    }

    @Test
    public void testLogout() throws IOException {
        userFileDAO.logIn("benson", "hello");
        userFileDAO.logout();
        
        assertNull(userFileDAO.getCurrentUser());
    }

    @Test
    public void testGetCurrentUser() throws IOException {
        userFileDAO.logIn("benson", "hello");
        UserLogin user = userFileDAO.getCurrentUser();

        assertNotNull(user);
        assertEquals("benson", user.getUsername());
    }

    @Test
    public void testGetCurrentUserNotFound() {
        assertNull(userFileDAO.getCurrentUser());
    }

    @Test
    public void testCreateUser() throws IOException {
        userFileDAO.createUser("Kool", "Kid");
        UserLogin actual = userFileDAO.getCurrentUser();
        
        assertNotNull(actual);
        assertEquals("Kool", actual.getUsername());
        assertEquals("Kid", actual.getPassword());
    }

    @Test
    public void testCreateUserFail() throws IOException {
        userFileDAO.createUser("benson", "heehee");
        userFileDAO.logout();
        userFileDAO.createUser("benson", "heeheehee"); //can't make a new user with the same name
        UserLogin actual = userFileDAO.getCurrentUser();
        assertNull(actual);
    }

    @Test
    public void testAddContribution() throws IOException {
        userFileDAO.logIn("benson", "hello");
        userFileDAO.addContribution(100);
        
        UserLogin user = userFileDAO.getCurrentUser();
        assertNotNull(user);
        assertEquals(100, user.getContribution());
    }

}
