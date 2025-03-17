package com.ufund.api.ufundapi.persistence;

import java.io.IOException;

import com.ufund.api.ufundapi.model.User;

public interface UserDAO {
    
    User logIn(String username) throws IOException;

    void logout() throws IOException;

    User getCurrentUser() throws IOException;

}