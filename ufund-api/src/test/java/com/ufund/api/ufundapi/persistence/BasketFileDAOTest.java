package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.UserLogin;

@Tag("Persistence-tier")
public class BasketFileDAOTest {
    BasketFileDAO basketFileDAO;
    CupboardFileDAO cupboardFileDAO;
    UserFileDAO userFileDAO;

    UserLogin[] testUsers;
    ObjectMapper mockObjectMapper;

    @BeforeEach
    public void setupBasketFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);

        testUsers = new UserLogin[3];
        testUsers[0] = new UserLogin("admin", "12345");
        testUsers[1] = new UserLogin("benson", "hello");
        testUsers[2] = new UserLogin("Jimmy", "lol");

        when(mockObjectMapper.readValue(new File("doesnt_matter.txt"), UserLogin[].class))
            .thenReturn(testUsers);
        
        basketFileDAO = new BasketFileDAO("doesnt_matter.txt", mockObjectMapper);

        cupboardFileDAO = mock(CupboardFileDAO.class);
        when(cupboardFileDAO.getNeed(99)).thenReturn(new Need(99, "Toilet Paper", 100, 10.00));
        when(cupboardFileDAO.getNeed(100)).thenReturn(new Need(100, "Paper Plates", 50, 5.00));
        when(cupboardFileDAO.getNeed(101)).thenReturn(new Need(101, "Paper Platters", 50, 5.00));

        try {
            java.lang.reflect.Field field = BasketFileDAO.class.getDeclaredField("cupboardFileDAO");
            field.setAccessible(true);
            field.set(basketFileDAO, cupboardFileDAO);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to set cupboardFileDAO field", e);
        }

        basketFileDAO.addNeed("admin", 99, 100);
        basketFileDAO.addNeed("benson", 100, 50);
        basketFileDAO.addNeed("jimmy", 101, 50);
    }

    @Test
    public void testDeleteNeed1() {
        boolean result = assertDoesNotThrow(() -> basketFileDAO.deleteNeed("admin", 99), "Unexpected exception thrown");
        assertEquals(result, true);
        assertEquals(basketFileDAO.getNeeds("admin").length, 0);
    }

    @Test
    public void testDeleteNeed2() {
        boolean result = assertDoesNotThrow(() -> basketFileDAO.deleteNeed("benson", 100), "Unexpected exception thrown");
        assertEquals(result, true);
        assertEquals(basketFileDAO.getNeeds("benson").length, 0);
    }

    @Test
    public void testDeleteNeed3() {
        boolean result = assertDoesNotThrow(() -> basketFileDAO.deleteNeed("jimmy", 101), "Unexpected exception thrown");
        assertEquals(result, true);
        assertEquals(basketFileDAO.getNeeds("jimmy").length, 0);
    }

    @Test
    public void testGetNeeds1() {
        Need[] basket = basketFileDAO.getNeeds("admin");
        assertEquals(basket.length, 1);
    }

    @Test
    public void testGetNeeds2() {
        Need[] basket = basketFileDAO.getNeeds("benson");
        assertEquals(basket.length, 1);
    }

    @Test
    public void testGetNeeds3() {
        Need[] basket = basketFileDAO.getNeeds("jimmy");
        assertEquals(basket.length, 1);
    }

    @Test
    public void testAddNeed1() {
        when(cupboardFileDAO.getNeed(101)).thenReturn(new Need(101, "Paper Platters", 50, 5.00));
        boolean result = assertDoesNotThrow(() -> basketFileDAO.addNeed("admin", 101, 10), "Unexpected exception thrown");
        assertEquals(result, true);
        assertEquals(basketFileDAO.getNeeds("admin").length, 2);
    }

    @Test
    public void testAddNeed2() {
        when(cupboardFileDAO.getNeed(99)).thenReturn(new Need(99, "Toilet Paper", 100, 10.00));
        boolean result = assertDoesNotThrow(() -> basketFileDAO.addNeed("benson", 99, 10), "Unexpected exception thrown");
        assertEquals(result, true);
        assertEquals(basketFileDAO.getNeeds("admin").length, 1);
    }

    @Test
    public void testAddNeed3() {
        when(cupboardFileDAO.getNeed(100)).thenReturn(new Need(100, "Paper Plates", 50, 5.00));
        boolean result = assertDoesNotThrow(() -> basketFileDAO.addNeed("jimmy", 100, 10), "Unexpected exception thrown");
        assertEquals(result, true);
        assertEquals(basketFileDAO.getNeeds("admin").length, 1);
    }

    @Test
    public void testDeleteNeedNotFound() {
        boolean result = assertDoesNotThrow(() -> basketFileDAO.deleteNeed("admin", 98), "Unexpected exception thrown");
        assertEquals(result, false);
        assertEquals(basketFileDAO.getNeeds("admin").length, 1);
    }

    @Test
    public void testSaveException() throws IOException {
        when(cupboardFileDAO.getNeed(99)).thenReturn(new Need(99, "Toilet Paper", 100, 10.00));

        doThrow(new IOException())
            .when(mockObjectMapper)
                .writeValue(any(File.class),any(UserLogin[].class));

        assertThrows(IOException.class,
                        () -> basketFileDAO.addNeed("admin", 102, 100),
                        "IOException not thrown");
    }

    @Test
    public void testConstructorException() {
        // Mock ObjectMapper
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);
        
        // Force an IOException when readValue is called
        try {
            doThrow(new IOException()).when(mockObjectMapper)
                .readValue(any(File.class), eq(UserLogin[].class));
        } 
        catch (IOException e) {
            throw new RuntimeException("Unexpected exception during test setup", e);
        }

        // Verify that constructing BasketFileDAO throws an IOException
        assertThrows(IOException.class,
                () -> new BasketFileDAO("doesnt_matter.txt", mockObjectMapper),
                "IOException not thrown as expected");
    }

}