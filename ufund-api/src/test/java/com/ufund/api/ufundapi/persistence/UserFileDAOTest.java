package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.UserLogin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Test the User File DAO class
 * 
 * @author Boya (Courtesy of SWEN Faculty)
 */
@Tag("Persistence-tier")
public class UserFileDAOTest {
    UserFileDAO userFileDAO;
    UserLogin[] testUser;
    ObjectMapper mockObjectMapper;

    /**
     * Before each test, we will create and inject a Mock Object Mapper to
     * isolate the tests from the underlying file
     * @throws IOException
     */
    @BeforeEach
    public void setupUserFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        testUser = new UserLogin[3];
        testUser[0] = new UserLogin("admin", "12345");
        testUser[1] = new UserLogin("benson", "hello");
        testUser[2] = new UserLogin("jimmy", "");

        // When the object mapper is supposed to read from the file
        // the mock object mapper will return the needs array above
        when(mockObjectMapper
            .readValue(new File("doesnt_matter.txt"),UserLogin[].class))
                .thenReturn(testUser);
        //userFileDAO = new UserFileDAO("doesnt_matter.txt",mockObjectMapper);
    }

    @Test
    public void testLogIn() throws IOException {
        testUser[1] = userFileDAO.logIn("benson", "hello");
        assertEquals(testUser[0].isLoggedIn(), true);
    }

    @Test
    public void testLogInFail() throws IOException {
        testUser[2] = userFileDAO.logIn("jimmy", "");
        assertEquals(testUser[1].isLoggedIn(), false);
    }

    @Test 
    public void testLogout() throws IOException {
        userFileDAO.logout();
        assertEquals(testUser[0].isLoggedIn(), false);
    }

    @Test 
    public void testGetCurrentUser() throws IOException {
        testUser[1] = userFileDAO.logIn("benson", "hello");
        UserLogin user = userFileDAO.getCurrentUser();
        assertEquals(user, testUser[1]);
    }

    @Test 
    public void testGetCurrentUserNotFound() throws IOException {
        userFileDAO.logout();
        UserLogin user = userFileDAO.getCurrentUser();
        assertEquals(user, null);
    }

    @Test 
    public void testCreateUser() throws IOException {
        UserLogin user = new UserLogin("Kool", "Kid");
        
        assertDoesNotThrow(() -> userFileDAO.createUser("Kool", "Kid"), "Unexpected exception thrown");
        UserLogin actual = userFileDAO.getCurrentUser();
        assertEquals(actual.getUsername(), user.getUsername());
        assertEquals(actual.getPassword(), user.getPassword());
        assertEquals(actual.getRole(), user.getRole());
        assertEquals(actual.isLoggedIn(), user.isLoggedIn());
    }
    
    @Test
    public void testConstructorException() throws IOException {
        // Setup
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);
        // We want to simulate with a Mock Object Mapper that an
        // exception was raised during JSON object deseerialization
        // into Java objects
        // When the Mock Object Mapper readValue method is called
        // from the HeroFileDAO load method, an IOException is
        // raised
        doThrow(new IOException())
            .when(mockObjectMapper)
                .readValue(new File("doesnt_matter.txt"),UserLogin[].class);

        // Invoke & Analyze
        // assertThrows(IOException.class,
                        // () -> new UserFileDAO("doesnt_matter.txt",mockObjectMapper),
                        // "IOException not thrown");
    }
}