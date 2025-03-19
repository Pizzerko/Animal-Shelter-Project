package com.ufund.api.ufundapi.persistence;
import java.io.IOException;
import com.ufund.api.ufundapi.model.UserLogin;
import org.springframework.stereotype.Service;

@Service
public class UserFileDAO implements UserDAO{
    
    private UserLogin currentUser = null;

    public UserLogin logIn(String username, String password) throws IOException{
        if(password == null || password.isEmpty() || username == null || username.isEmpty()) {
            return null;
        }
        currentUser = new UserLogin(username, password);
        currentUser.setLoggedIn(true);
        return currentUser;
    }

    public void logout() throws IOException {
        if(currentUser != null) {
            currentUser.setLoggedIn(false);
        }
        currentUser = null;
    }

    public UserLogin getCurrentUser() throws IOException {
        return currentUser;
    }

    public void createUser(String username, String password) throws IOException {
        if(password == null || password.isEmpty() || username == null || username.isEmpty()) {
            return;
        }
        currentUser = new UserLogin(username, password);
    }

}
