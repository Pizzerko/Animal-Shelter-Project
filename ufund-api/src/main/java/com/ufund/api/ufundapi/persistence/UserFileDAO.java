package com.ufund.api.ufundapi.persistence;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

import java.io.File;
import java.util.TreeMap;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.UserLogin;
import com.fasterxml.jackson.core.type.TypeReference;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class UserFileDAO implements UserDAO{
    Map<String, UserLogin> users;
    private UserLogin currentUser = null;
    private ObjectMapper objectMapper;
    private String filename;

    @Autowired
    public UserFileDAO(@Value("${users.file}") String filename, ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load();
    }
    
    // private UserLogin[] getUsersArray() {
    //     return getUsersArray(null);
    // }

    // private UserLogin[] getUsersArray(String containsText) {
    //     ArrayList<UserLogin> usersArrayList = new ArrayList<>();
        
    //     for(UserLogin user : users.values()) {
    //         if(containsText == null || user.get)
    //     }
    // }

    private boolean save() throws IOException {
        objectMapper.writeValue(new File(filename), users);
        return true;
    }

    private void load() throws IOException {
        File file = new File(filename);
        if (file.exists()) {
            users = objectMapper.readValue(file, new TypeReference<TreeMap<String, UserLogin>>() {});
        } else {
            users = new TreeMap<>(); // Initialize an empty map if the file doesn't exist
        }
    }

    public UserLogin logIn(String username, String password) throws IOException{
        synchronized(users) {
            if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
                return null;
            }

            UserLogin user = users.get(username);
            if (user != null) {
                if(user.getPassword().equals(password)) {
                    user.setLoggedIn(true);
                    currentUser = user;
                    save(); // Persist the login status
                    return user;
                }
                else {
                    return null; // Invalid password
                }
            }
            else{
                createUser(username, password);
                save();
                return currentUser;
            }
        }
    }

    public void logout() throws IOException {
        synchronized(users) {
            if(currentUser != null) {
                currentUser.setLoggedIn(false);
            }
            currentUser = null;
            save();
        }
    }

    public UserLogin getCurrentUser() {
        return currentUser;
    }

    public void createUser(String username, String password) throws IOException {
        synchronized(users) {
            if(password == null || password.isEmpty() || username == null || username.isEmpty() || users.containsKey(username)) {
                return;
            }
            currentUser = new UserLogin(username, password);
            currentUser.setLoggedIn(true);
            users.put(username, currentUser);
            save();
        }
    }

    public void addContribution(Number contribution) throws IOException {
        synchronized(users) {
            currentUser.addContribution(contribution.intValue());
            save();
        }
    }
}
