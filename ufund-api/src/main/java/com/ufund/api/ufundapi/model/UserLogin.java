package com.ufund.api.ufundapi.model;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

public class UserLogin {

    static final String STRING_FORMAT = "User [username=%s, role=%s, isLoggedIn=%b]";

    @JsonProperty("username") private String username;
    @JsonProperty("password") private String password;
    @JsonProperty("role") private String role;
    @JsonProperty("isLoggedIn") private boolean isLoggedIn;
    @JsonProperty("contribution") private int contribution;


    public UserLogin(@JsonProperty String username, @JsonProperty String password) {
        this.username = username;
        role = "helper";
        this.password = password;
        if(username.equals("admin")) {
            role = "admin";
        }
        isLoggedIn = false;
        contribution = 0;
    }
    
    public String getRole() {
        return role;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public boolean isLoggedIn() {
        return isLoggedIn;
    }
    public int getContribution() {
        return contribution;
    }

    public void setLoggedIn(boolean isLoggedIn) {
        this.isLoggedIn = isLoggedIn;
    }

    public void addContribution(int contribution) {
        this.contribution += contribution;
    }

    @Override
    public String toString() {
        return String.format(STRING_FORMAT, username, role, isLoggedIn, contribution);
    }

}
