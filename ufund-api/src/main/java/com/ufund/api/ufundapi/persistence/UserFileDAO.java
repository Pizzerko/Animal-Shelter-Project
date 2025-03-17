package com.ufund.api.ufundapi.persistence;
import com.ufund.api.ufundapi.model.User;

public class UserFileDAO {
    
    private User currentUser = null;

    private User logIn(String username) {
        if(username.equals("admin")) {
            currentUser = new User("admin");
        }
        else {
            currentUser = new User(username);
        }
        return currentUser;
    }

    private void logout() {
        currentUser = null;
    }

    private User getCurrentUser() {
        return currentUser;
    }

}
