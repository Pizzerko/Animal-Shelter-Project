package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Value;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.UserLogin;

public class LeaderboardFileDAO implements LeaderboardDAO{
    Map<Integer, UserLogin> cache;
    private ObjectMapper objectMapper;
    private static int nextId;
    private String filename;
    
    public LeaderboardFileDAO(@Value("${users.file}") String filename,ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load();
    }

    private boolean save() throws IOException {
        UserLogin[] userLogins = getUserLogins();
        objectMapper.writeValue(new File(filename), userLogins);
        return true;
    }

    private boolean load() throws IOException {
        cache = new TreeMap<>();
        nextId = 0;
        UserLogin[] userLogin = objectMapper.readValue(new File(filename), UserLogin[].class);
        for(UserLogin user : userLogin) {
            cache.put(nextId++, user);
        }
        return true;
    }


    @Override
    public UserLogin[] getUserLogins() throws IOException {
        ArrayList<UserLogin> userArrayList = new ArrayList<>();

        for(UserLogin user : cache.values()) {
            userArrayList.add(user);
        }

        UserLogin[] userLogin = new UserLogin[userArrayList.size()];
        userArrayList.toArray(userLogin);
        return userLogin;
    }

    @Override
    public UserLogin[] getTopContributors() throws IOException {
        UserLogin[] userLogin = getUserLogins();
        UserLogin[] topFiveContributors = new UserLogin[5];

        bubbleSort(userLogin, userLogin.length);
        
        for(int i = 0; i < 5; i++) {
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
