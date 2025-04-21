package com.ufund.api.ufundapi.model;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Represents a UserLogin entity with attributes for username, password, role, login status, and contribution.
 * 
 * This class encapsulates the details of a user, including their username, password, role (e.g., admin or helper),
 * login status, and contribution. It provides methods to access and modify these attributes in a controlled manner.
 * 
 * The class is designed to be serialized and deserialized using Jackson annotations.
 * 
 * @author Team 9
 */
public class UserLogin {

    static final String STRING_FORMAT = "User [username=%s, role=%s, isLoggedIn=%b]";

    @JsonProperty("username") 
    private String username;

    @JsonProperty("password") 
    private String password;

    @JsonProperty("role") 
    private String role;

    @JsonProperty("isLoggedIn") 
    private boolean isLoggedIn;

    @JsonProperty("contribution") 
    private int contribution;

    /**
     * Constructs a UserLogin object with the specified username and password.
     * 
     * By default, the role is set to "helper" unless the username is "admin", in which case the role is set to "admin".
     * The user is initialized as not logged in, and their contribution is set to 0.
     * 
     * @param username The username of the user.
     * @param password The password of the user.
     */
    public UserLogin(@JsonProperty String username, @JsonProperty String password) {
        this.username = username;
        role = "helper";
        this.password = password;
        if (username.equals("admin")) {
            role = "admin";
        }
        isLoggedIn = false;
        contribution = 0;
    }

    /**
     * Gets the role of the user.
     * 
     * @return The role of the user (e.g., "admin" or "helper").
     */
    public String getRole() {
        return role;
    }

    /**
     * Gets the username of the user.
     * 
     * @return The username of the user.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Gets the password of the user.
     * 
     * @return The password of the user.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Checks if the user is currently logged in.
     * 
     * @return True if the user is logged in, false otherwise.
     */
    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    /**
     * Sets the login status of the user.
     * 
     * @param isLoggedIn True to set the user as logged in, false to set as logged out.
     */
    public void setLoggedIn(boolean isLoggedIn) {
        this.isLoggedIn = isLoggedIn;
    }

    /**
     * Gets the contribution of the user.
     * 
     * @return The contribution of the user.
     */
    public int getContribution() {
        return contribution;
    }

    /**
     * Adds a specified amount to the user's contribution.
     * 
     * @param contribution The amount to add to the user's contribution.
     */
    public void addContribution(int contribution) {
        this.contribution += contribution;
    }

    /**
     * Returns a string representation of the UserLogin object.
     * 
     * @return A string containing the username, role, and login status of the user.
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT, username, role, isLoggedIn);
    }
}
