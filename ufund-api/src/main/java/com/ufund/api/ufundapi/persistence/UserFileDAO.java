package com.ufund.api.ufundapi.persistence;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.UserLogin;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class UserFileDAO implements UserDAO{
    Map<Integer, UserLogin> users;
    private UserLogin currentUser = null;
    private ObjectMapper objectMapper;
    private String filename;

    // public UserFileDAO(@Value("${userlogin.file}") String filename, ObjectMapper objectMapper) throws IOException {
    //     this.filename = filename;
    //     this.objectMapper = objectMapper;
    //     load();
    // }
    
    // private UserLogin[] getUsersArray() {
    //     return getUsersArray(null);
    // }

    // private UserLogin[] getUsersArray(String containsText) {
    //     ArrayList<UserLogin> usersArrayList = new ArrayList<>();
        
    //     for(UserLogin user : users.values()) {
    //         if(containsText == null || user.get)
    //     }
    // }
    public UserLogin logIn(String username, String password) throws IOException{
        if(password == null || password.isEmpty() || username == null || username.isEmpty()) {
            return null;
        }
        currentUser = new UserLogin(username, password);
        currentUser.setLoggedIn(true);
        return currentUser;
    }

    public void logout() throws IOException {
        if(currentUser != null) {
            currentUser.setLoggedIn(false);
        }
        currentUser = null;
    }

    public UserLogin getCurrentUser() {
            return currentUser;
    }

    public void createUser(String username, String password) throws IOException {
        if(password == null || password.isEmpty() || username == null || username.isEmpty()) {
            return;
        }
        currentUser = new UserLogin(username, password);
    }

    public int addContribution(Number contribution) throws IOException {
        currentUser.addContribution(contribution.intValue());

        return 1;
    }
}
