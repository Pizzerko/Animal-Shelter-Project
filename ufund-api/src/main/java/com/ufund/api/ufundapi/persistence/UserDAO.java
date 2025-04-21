package com.ufund.api.ufundapi.persistence;

import java.io.IOException;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.UserLogin;

/**
 * Defines the interface for UserLogin object persistence
 * 
 * @author Team 9
 */
public interface UserDAO {

    /**
     * Logs in, saves, and sets the current user as the {@linkplain UserLogin user}
     * 
     * @param username The current user's username
     * @param pass The current user's password
     * 
     * @return The current user that is now logged in
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    UserLogin logIn(String username, String pass) throws IOException;

    /**
     * Logs out and saves the current {@linkplain UserLogin user}
     *
     * @throws IOException if underlying storage cannot be accessed
     */
    void logout() throws IOException;

    /**
     * Gets the current {@linkplain UserLogin user}
     * 
     * @return The current logged in {@link UserLogin user} 
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    UserLogin getCurrentUser() throws IOException;

    /**
     * Creates and saves a new {@linkplain UserLogin user}
     * 
     * @param username The user's username
     * @param pass The user's password
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    void createUser(String username, String pass) throws IOException;

    /**
     * Updates and saves a {@linkplain UserLogin Need}
     * 
     * @param contribution The contribution that has to be added to the user's
     * current contribution
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    void addContribution(Number contribution) throws IOException;
}