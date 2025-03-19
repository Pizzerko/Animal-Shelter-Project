package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import com.ufund.api.ufundapi.model.UserLogin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Test the User File DAO class
 */
@Tag("Persistence-tier")
public class UserFileDAOTest {
    private UserFileDAO userFileDAO;

    @BeforeEach
    public void setupUserFileDAO() {
        userFileDAO = new UserFileDAO(); 
    }

    @Test
    public void testLogIn() throws IOException {
        UserLogin user = userFileDAO.logIn("benson", "hello");
        
        assertNotNull(user);
        assertTrue(user.isLoggedIn());
        assertEquals("benson", user.getUsername());
        assertEquals("hello", user.getPassword());
    }

    @Test
    public void testLogInFail() throws IOException {
        UserLogin user = userFileDAO.logIn("jimmy", "");
        
        assertNull(user);
    }

    @Test
    public void testLogout() throws IOException {
        userFileDAO.logIn("admin", "12345");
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
}
