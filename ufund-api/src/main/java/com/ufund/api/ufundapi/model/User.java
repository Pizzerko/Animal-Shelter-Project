package com.ufund.api.ufundapi.model;
import com.fasterxml.jackson.annotation.JsonProperty;

public class User {

    static final String STRING_FORMAT = "User [username=%s, role=%s, isLoggedIn=%b]";

    @JsonProperty("username") private String username;
    @JsonProperty("role") private String role;
    @JsonProperty("isLoggedIn") private boolean isLoggedIn;


    public User(@JsonProperty String user) {
        username = user;
        role = "admin";
        if(!username.equals("admin")) {
            role = "helper";
        }
        isLoggedIn = true;
    }

    public String getRole() {
        return role;
    }
    public String getUsername() {
        return username;
    }
    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    @Override
    public String toString() {
        return String.format(STRING_FORMAT, username, role, isLoggedIn);
    }

}
