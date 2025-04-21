package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * The unit test suite for the UserLogin class
 * 
 * @author Team 9
 */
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
        Boolean expected_login1 = false;

        String expected_username2 = "benson";
        String expected_password2 = "hello";
        String expected_role2 = "helper";
        Boolean expected_login2 = false;

        String expected_username3 = "jimmy";
        String expected_password3 = "lol";
        String expected_role3 = "helper";
        Boolean expected_login3 = false;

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
    public void testGetRole() {
        String role1 = users[0].getRole();
        assertEquals(role1, "admin");

        String role2 = users[1].getRole();
        assertEquals(role2, "helper");

        String role3 = users[2].getRole();
        assertEquals(role3, "helper");
    }

    @Test
    public void testGetUsername() {
        String username1 = users[0].getUsername();
        assertEquals(username1, "admin");

        String username2 = users[1].getUsername();
        assertEquals(username2, "benson");

        String username3 = users[2].getUsername();
        assertEquals(username3, "jimmy");
    }

    @Test
    public void testGetPassword() {
        String password1 = users[0].getPassword();
        assertEquals(password1, "12345");

        String password2 = users[1].getPassword();
        assertEquals(password2, "hello");

        String password3 = users[2].getPassword();
        assertEquals(password3, "lol");
    }

    @Test
    public void testIsLoggedIn() {
        boolean isLoggedIn1 = users[0].isLoggedIn();
        assertEquals(isLoggedIn1, false);

        boolean isLoggedIn2 = users[1].isLoggedIn();
        assertEquals(isLoggedIn2, false);

        boolean isLoggedIn3 = users[2].isLoggedIn();
        assertEquals(isLoggedIn3, false);
    }

    @Test
    public void testSetLoggedIn() {
        Boolean expected_login1 = true;
        Boolean expected_login2 = true;
        Boolean expected_login3 = true;

        users[0].setLoggedIn(true);
        users[1].setLoggedIn(true);
        users[2].setLoggedIn(true);

        assertEquals(expected_login1, users[0].isLoggedIn());
        assertEquals(expected_login2, users[1].isLoggedIn());
        assertEquals(expected_login3, users[2].isLoggedIn());
    }

    @Test
    public void testGetContribution() {
        int expected_contribution1 = 0;
        int expected_contribution2 = 50;
        int expected_contribution3 = 100;

        users[0].addContribution(0);
        users[1].addContribution(50);   
        users[2].addContribution(100);

        assertEquals(expected_contribution1, users[0].getContribution());
        assertEquals(expected_contribution2, users[1].getContribution());
        assertEquals(expected_contribution3, users[2].getContribution());
    }

    @Test
    public void testToString() {
        String expected_string1 = String.format(UserLogin.STRING_FORMAT, users[0].getUsername(), users[0].getRole(), users[0].isLoggedIn());
        String expected_string2 = String.format(UserLogin.STRING_FORMAT, users[1].getUsername(), users[1].getRole(), users[1].isLoggedIn());
        String expected_string3 = String.format(UserLogin.STRING_FORMAT, users[2].getUsername(), users[2].getRole(), users[2].isLoggedIn());

        String actual_string1 = users[0].toString();
        String actual_string2 = users[1].toString();
        String actual_string3 = users[2].toString();

        assertEquals(expected_string1, actual_string1);
        assertEquals(expected_string2, actual_string2);
        assertEquals(expected_string3, actual_string3);
    }
}
