package com.ufund.api.ufundapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.ufund.api.ufundapi.persistence.UserDAO;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.UserLogin;

/**
 * Handles the REST API requests for the User resource
 * <p>
 * {@literal @}RestController Spring annotation identifies this class as a REST API
 * method handler to the Spring framework
 * 
 * @author Benson Zhou
 */

@RestController
@RequestMapping("users")
public class UserController {
    private static final Logger LOG = Logger.getLogger(UserController.class.getName());
    private UserDAO userDao;

    public UserController(UserDAO userDao) {
        this.userDao = userDao;
    }
    
    @PostMapping("/login")
    public ResponseEntity<String> Login(@RequestBody UserLogin user) {
        LOG.info("POST /users/login");
        try {
            UserLogin auth = userDao.logIn(user.getUsername(), user.getPassword());
            if(auth == null) {
                LOG.warning("Failed login attempt for user " + user.getUsername());
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            } else {
                LOG.info("User " + user.getUsername() + " (" + user.getRole() + ") " + " logged in successfully.");
                String token = user.getUsername();
                String role = user.getRole();
                return ResponseEntity.ok().body("{\"token\": \"" + token + "\", \"role\": \"" + role + "\"}");
            }
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<UserLogin> Logout() {
        LOG.info("POST /users/logout");
        try {
            userDao.logout();
            return new ResponseEntity<>(HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Updates the contribution of the user if that user exists
     * 
     * @param contribution the number of the contribution that needs to be added
     * 
     * @return ResponseEntity with HTTP status of OK if updated<br>
     * ResponseEntity with HTTP status of NOT_FOUND if not found<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @PutMapping("/{username}")
    public ResponseEntity<UserLogin> Contribution(@RequestBody Number contribution) {
        LOG.info("PUT /users/{username}");
        try {
            if (userDao.addContribution(contribution) != 0)
                return new ResponseEntity<>(HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}