package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import com.ufund.api.ufundapi.persistence.UserDAO;
import com.ufund.api.ufundapi.model.UserLogin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * Test the User Controller class
 * 
 * @author Team 9
 */
@Tag("Controller-tier")
public class UserControllerTest {
    private UserController userController;
    private UserDAO mockUserDAO;

    @BeforeEach
    public void setupUserController() {
        mockUserDAO = mock(UserDAO.class);
        userController = new UserController(mockUserDAO);
    }

    @Test
    public void testLogin1() throws IOException{
        UserLogin mockUser = new UserLogin("admin", "12345");
        when(mockUserDAO.logIn("admin", "12345")).thenReturn(mockUser);
        ResponseEntity<String> response = userController.Login(mockUser);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().contains("\"token\": \"admin\""));
        assertTrue(response.getBody().contains("\"role\": \"admin\""));
    }

    @Test
    public void testLogin2() throws IOException {
        UserLogin mockUser = new UserLogin("user", "wrongpassword");
        when(mockUserDAO.logIn("user", "wrongpassword")).thenReturn(null);
        ResponseEntity<String> response = userController.Login(mockUser);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testLogin3() throws IOException {
        UserLogin mockUser = new UserLogin("admin", "12345");
        when(mockUserDAO.logIn(anyString(), anyString())).thenThrow(new RuntimeException());
        ResponseEntity<String> response = userController.Login(mockUser);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testLogout1() throws IOException {
        ResponseEntity<UserLogin> response = userController.Logout();
        assertEquals(HttpStatus.OK, response.getStatusCode()); 
        verify(mockUserDAO, times(1)).logout();
    }

    @Test
    public void testLogout2() throws IOException {
        doThrow(new RuntimeException()).when(mockUserDAO).logout();
        ResponseEntity<UserLogin> response = userController.Logout();
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        verify(mockUserDAO, times(1)).logout();
    }

    @Test
    public void testContribution() {
        ResponseEntity<UserLogin> response = userController.Contribution(100);
        assertEquals(HttpStatus.OK, response.getStatusCode()); 
    }
}
