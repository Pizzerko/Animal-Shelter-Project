package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.UserLogin;

/**
 * Implements the functionality for JSON file-based peristance for the Leaderboard made up
 * up of UserLogins
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of this
 * class and injects the instance into other classes as needed
 * 
 * @author Team 9
 */
@Component
public class LeaderboardFileDAO implements LeaderboardDAO{
    Map<String, UserLogin> cache;
    private ObjectMapper objectMapper;
    private String filename;
    
    /**
     * Creates a Leaderboard File Data Access Object
     * 
     * @param filename Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization and deserialization
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    public LeaderboardFileDAO(@Value("${users.file}") String filename,ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load();
    }

    /**
     * Loads {@linkplain UserLogin users} from the JSON file into the map
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    private void load() throws IOException {
        File file = new File(filename);
        if (file.exists()) {
            cache = objectMapper.readValue(file, new TypeReference<TreeMap<String, UserLogin>>() {});
        } else {
            cache = new TreeMap<>();
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public UserLogin[] getUserLogins() throws IOException {
        load(); // Reload the data from the file to ensure it's up to date
        ArrayList<UserLogin> userArrayList = new ArrayList<>(cache.values());

        UserLogin[] userLogin = new UserLogin[userArrayList.size()];
        userArrayList.toArray(userLogin);
        return userLogin;
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public UserLogin[] getTopContributors() throws IOException {
        UserLogin[] userLogin = getUserLogins();
        UserLogin[] topFiveContributors = new UserLogin[5];

        bubbleSort(userLogin, userLogin.length);
        
        for(int i = 0; i < Math.min(5, userLogin.length); i++) {
            topFiveContributors[i] = userLogin[i];
        }

        return topFiveContributors;
    }
    
    /**
     * Sorts the provided UserLogins in descending order based on their contribution
     * 
     * @param arr The array of all the UserLogins
     * @param n The number of UserLogins
     * 
     */
    private static void bubbleSort(UserLogin[] arr, int n){
        int i, j;
        UserLogin temp;
        boolean swapped;
        for (i = 0; i < n - 1; i++) {
            swapped = false;
            for (j = 0; j < n - i - 1; j++) {
                if (arr[j].getContribution() < arr[j + 1].getContribution()) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            if (swapped == false)
                break;
        }
    }
}
