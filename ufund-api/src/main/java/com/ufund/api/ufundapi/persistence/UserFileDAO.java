package com.ufund.api.ufundapi.persistence;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

import java.io.File;
import java.util.TreeMap;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.UserLogin;
import com.fasterxml.jackson.core.type.TypeReference;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Implements the functionality for JSON file-based persistence for the UserLogins
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of this
 * class and injects the instance into other classes as needed
 * 
 * @author Team 9
 */
@Service
public class UserFileDAO implements UserDAO{
    Map<String, UserLogin> users;
    private UserLogin currentUser = null;
    private ObjectMapper objectMapper;
    private String filename;

    /**
     * Creates a User File Data Access Object
     * 
     * @param filename Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization and deserialization
     * 
     * @throws IOException when file cannot be accessed or read from
     */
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

    /**
     * Saves the {@linkplain UserLogin users} from the map into the file as an array of JSON objects
     * 
     * @return true if the {@link Need needs} were written successfully
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        objectMapper.writeValue(new File(filename), users);
        return true;
    }

    /**
     * Loads {@linkplain UserLogin users} from the JSON file into the map
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    private void load() throws IOException {
        File file = new File(filename);
        if (file.exists()) {
            users = objectMapper.readValue(file, new TypeReference<TreeMap<String, UserLogin>>() {});
        } else {
            users = new TreeMap<>(); // Initialize an empty map if the file doesn't exist
        }
    }

    /**
    ** {@inheritDoc}
     */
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

    /**
    ** {@inheritDoc}
     */
    public void logout() throws IOException {
        synchronized(users) {
            if(currentUser != null) {
                currentUser.setLoggedIn(false);
            }
            currentUser = null;
            save();
        }
    }

    /**
    ** {@inheritDoc}
     */
    public UserLogin getCurrentUser() {
        return currentUser;
    }

    /**
    ** {@inheritDoc}
     */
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

    /**
    ** {@inheritDoc}
     */
    public void addContribution(Number contribution) throws IOException {
        synchronized(users) {
            currentUser.addContribution(contribution.intValue());
            save();
        }
    }
}
