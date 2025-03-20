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

@Tag("Persistence-tier")
public class BasketFileDAOTest {
    BasketFileDAO basketFileDAO;
    CupboardFileDAO cupboardFileDAO;
    Need[] testNeeds;
    ObjectMapper mockObjectMapper;

    /**
     * Before each test, we will create and inject a Mock Object Mapper to
     * isolate the tests from the underlying file
     * @throws IOException
     */
    @BeforeEach
    public void setupBasketFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        testNeeds = new Need[3];
        testNeeds[0] = new Need(99,"Toilet Paper",100,10.00);
        testNeeds[1] = new Need(100,"Paper Plates",50,5.00);
        testNeeds[2] = new Need(101,"Paper Platters",50,5.00);

        // When the object mapper is supposed to read from the file
        // the mock object mapper will return the needs array above
        when(mockObjectMapper
            .readValue(new File("doesnt_matter1.txt"),Need[].class))
                .thenReturn(testNeeds);
        cupboardFileDAO = new CupboardFileDAO("doesnt_matter1.txt",mockObjectMapper);

        mockObjectMapper = mock(ObjectMapper.class);
        testNeeds = new Need[2];
        testNeeds[0] = new Need(99,"Toilet Paper",100,10.00);
        testNeeds[1] = new Need(100,"Paper Plates",50,5.00);

        // When the object mapper is supposed to read from the file
        // the mock object mapper will return the needs array above
        when(mockObjectMapper
            .readValue(new File("doesnt_matter2.txt"),Need[].class))
                .thenReturn(testNeeds);
        basketFileDAO = new BasketFileDAO("doesnt_matter2.txt",mockObjectMapper);

        try {
            java.lang.reflect.Field field = BasketFileDAO.class.getDeclaredField("cupboardFileDAO");
            field.setAccessible(true);
            field.set(basketFileDAO, cupboardFileDAO);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to set cupboardFileDAO field", e);
        }
    }

    @Test
    public void testDeleteNeed1() {
        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.deleteNeed(99),
                            "Unexpected exception thrown");

        // Analzye
        assertEquals(result,true);
        // We check the internal tree map size against the length
        // of the test need array - 1 (because of the delete)
        // Because need attribute of NeedFileDAO is package private
        // we can access it directly
        assertEquals(basketFileDAO.basket.size(),testNeeds.length-1);
    }

    @Test
    public void testDeleteNeed2() {
        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.deleteNeed(100),
                            "Unexpected exception thrown");

        // Analzye
        assertEquals(result,true);
        // We check the internal tree map size against the length
        // of the test need array - 1 (because of the delete)
        // Because need attribute of NeedFileDAO is package private
        // we can access it directly
        assertEquals(basketFileDAO.basket.size(),testNeeds.length-1);
    }

    @Test
    public void testDeleteNeed3() {
        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.deleteNeed(101),
                            "Unexpected exception thrown");

        // Analzye
        assertEquals(result,false);
        // We check the internal tree map size against the length
        // of the test need array - 1 (because of the delete)
        // Because need attribute of NeedFileDAO is package private
        // we can access it directly
        assertEquals(basketFileDAO.basket.size(),testNeeds.length);
    }

    @Test
    public void testGetNeeds1() {
        // Invoke
        Need[] basket = basketFileDAO.getNeeds();

        // Analyze
        assertEquals(basket.length,testNeeds.length);
        for (int i = 0; i < testNeeds.length;++i)
            assertEquals(basket[i],testNeeds[i]);
    }

    @Test
    public void testGetNeeds2() {
        // Invoke
        Need[] basket = basketFileDAO.getNeeds();

        // Analyze
        assertEquals(basket.length,testNeeds.length);
        for (int i = 0; i < testNeeds.length;++i)
            assertEquals(basket[i],testNeeds[i]);
    }


    @Test
    public void testGetNeeds3() {
        // Invoke
        Need[] basket = basketFileDAO.getNeeds();

        // Analyze
        assertEquals(basket.length,testNeeds.length);
        for (int i = 0; i < testNeeds.length;++i)
            assertEquals(basket[i],testNeeds[i]);
    }

    @Test
    public void testAddNeed1() {
        // Setup
        Need need = new Need(99,"Toilet Paper",100,10.00);

        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.addNeed(need.getId(), 1),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);

        boolean actual = false;
        Need[] needs = basketFileDAO.getNeeds();
        for (Need n : needs) {
            if (n.getId() == need.getId()) {
                actual = true;
                break;
            }
        }
        assertEquals(actual,result);
    }

    @Test
    public void testAddNeed2() {
        // Setup
        Need need = new Need(103, "Lights", 1000, 0.75);

        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.addNeed(need.getId(), 1),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);

        boolean actual = false;
        Need[] needs = basketFileDAO.getNeeds();
        for (Need n : needs) {
            if (n.getId() == need.getId()) {
                actual = true;
                break;
            }
        }
        assertEquals(actual,result);
    }

    @Test
    public void testAddNeed3() {
        // Setup
        Need need = new Need(102, "Pens", 1000, 0.50);

        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.addNeed(need.getId(), 1),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);
        
        boolean actual = false;
        Need[] needs = basketFileDAO.getNeeds();
        for (Need n : needs) {
            if (n.getId() == need.getId()) {
                actual = true;
                break;
            }
        }
        assertEquals(actual,result);
    }

    @Test
    public void testSaveException() throws IOException{
        ObjectMapper exceptionMapper = mock(ObjectMapper.class);
        
        doThrow(new IOException())
            .when(exceptionMapper)
            .writeValue(any(File.class), any(Need[].class));
        
        Need[] initialNeeds = new Need[1];
        initialNeeds[0] = new Need(99,"Toilet Paper",100,10.00);
        
        when(exceptionMapper.readValue(any(File.class), eq(Need[].class)))
            .thenReturn(initialNeeds);
        
        BasketFileDAO exceptionBasketDAO = new BasketFileDAO("exception_test.txt", exceptionMapper);
        
        ObjectMapper cupboardMapper = mock(ObjectMapper.class);
        when(cupboardMapper.readValue(any(File.class), eq(Need[].class)))
            .thenReturn(new Need[]{new Need(102, "Q-Tips", 500, 0.25)});
        CupboardFileDAO testCupboardDAO = new CupboardFileDAO("test_cupboard.txt", cupboardMapper);
        
        try {
            java.lang.reflect.Field field = BasketFileDAO.class.getDeclaredField("cupboardFileDAO");
            field.setAccessible(true);
            field.set(exceptionBasketDAO, testCupboardDAO);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to set cupboardFileDAO field", e);
        }
        
        Need need = new Need(102, "Q-Tips", 500, 0.25);
        
        assertThrows(IOException.class,
                    () -> exceptionBasketDAO.addNeed(need.getId(), 1),
                    "IOException not thrown");
    }

    @Test
    public void testDeleteNeedNotFound() {
        // Invoke
        boolean result = assertDoesNotThrow(() -> basketFileDAO.deleteNeed(98),
                                                "Unexpected exception thrown");

        // Analyze
        assertEquals(result,false);
        assertEquals(basketFileDAO.basket.size(),testNeeds.length);
    }

    @Test
    public void testConstructorException() throws IOException {
        // Setup
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);
        // We want to simulate with a Mock Object Mapper that an
        // exception was raised during JSON object deseerialization
        // into Java objects
        // When the Mock Object Mapper readValue method is called
        // from the HeroFileDAO load method, an IOException is
        // raised
        doThrow(new IOException())
            .when(mockObjectMapper)
                .readValue(new File("doesnt_matter.txt"),Need[].class);

        // Invoke & Analyze
        assertThrows(IOException.class,
                        () -> new BasketFileDAO("doesnt_matter.txt",mockObjectMapper),
                        "IOException not thrown");
    }
}