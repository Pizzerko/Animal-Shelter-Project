package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;

import com.ufund.api.ufundapi.persistence.BasketDAO;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.UserLogin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * Test the Basket Controller class
 * 
 * @author Boya Li (Courtesy of: SWEN Faculty)
 */
@Tag("Controller-tier")
public class BasketControllerTest {
    private BasketController basketController;
    private BasketDAO mockBasketDAO;
    private UserLogin user;

    /**
     * Before each test, create a new BasketController object and inject
     * a mock Need DAO
     */
    @BeforeEach
    public void setupBasketController() {
        mockBasketDAO = mock(BasketDAO.class);
        basketController = new BasketController(mockBasketDAO);
        user = new UserLogin("Jimmy", "hello");
    }

    @Test
    public void testAddNeed() throws IOException { // updateNeed may throw IOException
        // Setup
        Need need = new Need(1,"Rice",100,5.0);

        when(mockBasketDAO.addNeed(user.getUsername(), need.getId(), 1)).thenReturn(true);
        ResponseEntity<Need> response = basketController.addNeed(user.getUsername(), need.getId(), 1);

        // Invoke
        response = basketController.addNeed(user.getUsername(), need.getId(), 1);

        // Analyze
        assertEquals(HttpStatus.OK,response.getStatusCode());
    }

    @Test
    public void testAddNeedFailed() throws IOException { // updateNeed may throw IOException
        // Setup
        Need need = new Need(500, "Pencil", 1000, 0.50);
        // when updateNeed is called, return true simulating successful
        // update and save
        when(mockBasketDAO.addNeed(user.getUsername(), need.getId(), 1)).thenReturn(false);

        // Invoke
        ResponseEntity<Need> response = basketController.addNeed(user.getUsername(), need.getId(), 1);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
    }

    @Test
    public void testAddNeedHandleException() throws IOException { // updateNeed may throw IOException
        // Setup
        Need need = new Need(500, "Pencil", 1000, 0.50);
        // When updateNeed is called on the Mock Need DAO, throw an IOException
        doThrow(new IOException()).when(mockBasketDAO).addNeed(user.getUsername(), need.getId(), 1);

        // Invoke
        ResponseEntity<Need> response = basketController.addNeed(user.getUsername(), need.getId(), 1);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    @Test
    public void testGetNeeds() throws IOException { // getNeeds may throw IOException
        // Setup
        Need[] needs = new Need[2];
        needs[0] = new Need(21, "Pencil", 1000, 0.50);
        needs[1] = new Need(22, "Pen", 500, 0.70);
        // When getNeeds is called return the needs created above
        when(mockBasketDAO.getNeeds(user.getUsername())).thenReturn(needs);

        // Invoke
        ResponseEntity<Need[]> response = basketController.getNeeds(user.getUsername());

        // Analyze
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(needs,response.getBody());
    }

    @Test
    public void testGetNeedsHandleException() throws IOException { // getNeeds may throw IOException
        // Setup
        // When getNeeds is called on the Mock Basket DAO, throw an IOException
        doThrow(new IOException()).when(mockBasketDAO).getNeeds(user.getUsername());

        // Invoke
        ResponseEntity<Need[]> response = basketController.getNeeds(user.getUsername());

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    @Test
    public void testDeleteNeed() throws IOException { // deleteNeed may throw IOException
        // Setup
        int needId = 99;
        // when deleteNeed is called return true, simulating successful deletion
        when(mockBasketDAO.deleteNeed(user.getUsername(), needId)).thenReturn(true);

        // Invoke
        ResponseEntity<Need> response = basketController.deleteNeed(user.getUsername(), needId);

        // Analyze
        assertEquals(HttpStatus.OK,response.getStatusCode());
    }

    @Test
    public void testDeleteNeedNotFound() throws IOException { // deleteNeed may throw IOException
        // Setup
        int needId = 99;
        // when deleteNeed is called return false, simulating failed deletion
        when(mockBasketDAO.deleteNeed(user.getUsername(), needId)).thenReturn(false);

        // Invoke
        ResponseEntity<Need> response = basketController.deleteNeed(user.getUsername(), needId);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
    }

    @Test
    public void testDeleteNeedHandleException() throws IOException { // deleteNeed may throw IOException
        // Setup
        int needId = 99;
        // When deleteNeed is called on the Mock Need DAO, throw an IOException
        doThrow(new IOException()).when(mockBasketDAO).deleteNeed(user.getUsername(), needId);

        // Invoke
        ResponseEntity<Need> response = basketController.deleteNeed(user.getUsername(), needId);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }
}