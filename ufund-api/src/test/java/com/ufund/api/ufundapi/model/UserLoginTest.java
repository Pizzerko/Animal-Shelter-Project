package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("Model-tier")
public class UserLoginTest {
    UserLogin[] users = new UserLogin[3];
    
    @BeforeEach
    public void setUp() {
        users[0] = new UserLogin("admin", "12345");
        users[1] = new UserLogin("benson", "hello");
        users[2] = new UserLogin("jimmy", "lol");
    }

    @Test
    public void testCtor() {
        String expected_username1 = "admin";
        String expected_password1 = "12345";
        String expected_role1 = "admin";
        Boolean expected_login1 = true;

        String expected_username2 = "benson";
        String expected_password2 = "hello";
        String expected_role2 = "helper";
        Boolean expected_login2 = true;


        String expected_username3 = "jimmy";
        String expected_password3 = "lol";
        String expected_role3 = "helper";
        Boolean expected_login3 = true;

        assertEquals(expected_username1, users[0].getUsername());
        assertEquals(expected_password1, users[0].getPassword());
        assertEquals(expected_role1, users[0].getRole());
        assertEquals(expected_login1, users[0].isLoggedIn());

        assertEquals(expected_username2, users[1].getUsername());
        assertEquals(expected_password2, users[1].getPassword());
        assertEquals(expected_role2, users[1].getRole());
        assertEquals(expected_login2, users[1].isLoggedIn());

        assertEquals(expected_username3, users[2].getUsername());
        assertEquals(expected_password3, users[2].getPassword());
        assertEquals(expected_role3, users[2].getRole());
        assertEquals(expected_login3, users[2].isLoggedIn());
    }

    @Test
    public void testRole() {
        String expected_role1 = "admin";
        String expected_role2 = "helper";
        String expected_role3 = "helper";
        
    }

    @Test
    public void testUsername() {    
        String expected_username1 = "admin";
        String expected_username2 = "benson";
        String expected_username3 = "jimmy";
        
    }

    @Test
    public void testPassword() {
        String expected_password1 = "12345";
        String expected_password2 = "hello";
        String expected_password3 = "lol";
        
    }
    
    @Test
    public void testLoggedIn() {

    }

    @Test
    public void testToString() {

    }
}
