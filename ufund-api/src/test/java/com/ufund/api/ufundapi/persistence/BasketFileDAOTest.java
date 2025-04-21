package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.UserLogin;

/**
 * Test the Basket File DAO class
 * 
 * @author Team 9
 */
@Tag("Persistence-tier")
public class BasketFileDAOTest {
    private BasketFileDAO basketFileDAO;
    private CupboardFileDAO cupboardFileDAO;
    private UserLogin user;

    private UserLogin[] testUsers;
    private ObjectMapper mockObjectMapper;

    @BeforeEach
    public void setupBasketFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);

        testUsers = new UserLogin[3];
        testUsers[0] = new UserLogin("admin", "12345");
        testUsers[1] = new UserLogin("benson", "hello");
        testUsers[2] = new UserLogin("jimmy", "lol");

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

        user = new UserLogin("jimmy", "hello");
    }
   
    @Test
    public void testConstructorException() {
        // Mock ObjectMapper
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);

        // Force an IOException when readValue is called
        try {
            doThrow(new IOException("Mocked IOException")).when(mockObjectMapper)
                .readValue(any(File.class), eq(new TypeReference<TreeMap<String, UserLogin>>() {}));
        } catch (IOException e) {
            throw new RuntimeException("Unexpected exception during test setup", e);
        }
    }

    @Test
    public void testSaveException() throws IOException {
        // Mock ObjectMapper
        ObjectMapper exceptionMapper = mock(ObjectMapper.class);

        // Force an IOException when writeValue is called
        doThrow(new IOException("Mocked IOException"))
            .when(exceptionMapper)
            .writeValue(any(File.class), any());

        // Mock cupboardFileDAO
        CupboardFileDAO mockCupboardDAO = mock(CupboardFileDAO.class);
        when(mockCupboardDAO.getNeed(99)).thenReturn(new Need(99, "Toilet Paper", 100, 10.00));

        // Set up the BasketFileDAO with the exception-mocking ObjectMapper
        BasketFileDAO exceptionBasketDAO = new BasketFileDAO("exception_test.txt", exceptionMapper);

        // Inject the mocked cupboardFileDAO
        try {
            java.lang.reflect.Field field = BasketFileDAO.class.getDeclaredField("cupboardFileDAO");
            field.setAccessible(true);
            field.set(exceptionBasketDAO, mockCupboardDAO);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to set cupboardFileDAO field", e);
        }

        // Verify that an IOException is thrown when addNeed is called
        assertThrows(IOException.class,
                () -> exceptionBasketDAO.addNeed("admin", 99, 1),
                "IOException not thrown as expected");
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
    public void testDeleteNeed4() {
        boolean result = assertDoesNotThrow(() -> basketFileDAO.deleteNeed("admin", 100), "Unexpected exception thrown");
        assertEquals(result, false);
        assertEquals(basketFileDAO.getNeeds("admin").length, 1);
    }

    @Test
    public void testDeleteAllNeeds() throws IOException {
        basketFileDAO.deleteAllNeeds("admin");
        assertEquals(basketFileDAO.getNeeds("admin").length, 0);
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
        // Setup
        Need need = new Need(99, "Toilet Paper", 100, 10.00);

        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.addNeed(user.getUsername(), need.getId(), 1),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);

        boolean actual = false;
        Need[] needs = basketFileDAO.getNeeds(user.getUsername());
        for (Need n : needs) {
            if (n.getId() == need.getId()) {
                actual = true;
                break;
            }
        }
        assertEquals(actual, result);
    }

    @Test
    public void testAddNeed2() {
        // Setup
        Need need = new Need(103, "Lights", 1000, 0.75);

        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.addNeed(user.getUsername(), need.getId(), 1),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);

        boolean actual = false;
        Need[] needs = basketFileDAO.getNeeds(user.getUsername());
        for (Need n : needs) {
            if (n.getId() == need.getId()) {
                actual = true;
                break;
            }
        }
        assertEquals(actual, result);
    }

    @Test
    public void testAddNeed3() throws IOException {
        // Setup
        Need need = new Need(102, "Pens", 1000, 0.50);

        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.addNeed(user.getUsername(), need.getId(), 1),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);

        basketFileDAO.addNeed(user.getUsername(), need.getId(), 5);
        basketFileDAO.addNeed(user.getUsername(), need.getId(), 5);

        boolean actual = false;
        Need[] needs = basketFileDAO.getNeeds(user.getUsername());
        for (Need n : needs) {
            if (n.getId() == need.getId()) {
                actual = true;
                break;
            }
        }
        assertEquals(actual, result);
    }
}