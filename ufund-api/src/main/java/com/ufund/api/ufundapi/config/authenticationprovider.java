/package com.ufund.api.ufundapi.config;

import com.ufund.api.ufundapi.persistence.UserDAO;
import com.ufund.api.ufundapi.model.UserLogin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;


@Component
public class authenticationprovider implements AuthenticationProvider{

    @Autowired
    private UserDAO userDAO;

    @Autowired
    public authenticationprovider(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws BadCredentialsException {
        String username = authentication.getName();
        String password = authentication.getCredentials().toString();
        try{
            UserLogin user = (UserLogin) userDAO.logIn(username, password);
            if(user == null) {
                throw new BadCredentialsException("Invalid username or password");
            }
            UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()   
            .username(user.getUsername())
            .password(user.getPassword())
            .roles(user.getRole())
            .build();
            return new UsernamePasswordAuthenticationToken(userDetails, password, userDetails.getAuthorities());
        }
        catch (Exception e) {
            throw new BadCredentialsException("Error accessing data");
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
} */
