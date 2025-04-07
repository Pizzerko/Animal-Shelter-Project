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
import com.ufund.api.ufundapi.model.UserLogin;

@Component
public class LeaderboardFileDAO implements LeaderboardDAO{
    Map<String, UserLogin> cache;
    private ObjectMapper objectMapper;
    private String filename;
    
    public LeaderboardFileDAO(@Value("${users.file}") String filename,ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load();
    }

    public void load() throws IOException {
        File file = new File(filename);
        if (file.exists()) {
            cache = objectMapper.readValue(file, new TypeReference<TreeMap<String, UserLogin>>() {});
        } else {
            cache = new TreeMap<>();
        }
    }


    @Override
    public UserLogin[] getUserLogins() throws IOException {
        load(); // Reload the data from the file to ensure it's up to date
        ArrayList<UserLogin> userArrayList = new ArrayList<>(cache.values());

        UserLogin[] userLogin = new UserLogin[userArrayList.size()];
        userArrayList.toArray(userLogin);
        return userLogin;
    }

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
    
    public static void bubbleSort(UserLogin[] arr, int n){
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
