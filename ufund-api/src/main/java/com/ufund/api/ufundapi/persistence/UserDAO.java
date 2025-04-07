package com.ufund.api.ufundapi.persistence;

import java.io.IOException;

import com.ufund.api.ufundapi.model.UserLogin;

public interface UserDAO {

    
    UserLogin logIn(String username, String pass) throws IOException;

    void logout() throws IOException;

    UserLogin getCurrentUser() throws IOException;

    void createUser(String username, String pass) throws IOException;

    void addContribution(Number contribution) throws IOException;
}