package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Test the Cupboard File DAO class
 * 
 * @author Anthony Jayson (Courtesy of SWEN Faculty)
 */
@Tag("Persistence-tier")
public class CupboardFileDAOTest {
    CupboardFileDAO cupboardFileDAO;
    Need[] testNeeds;
    ObjectMapper mockObjectMapper;

    /**
     * Before each test, we will create and inject a Mock Object Mapper to
     * isolate the tests from the underlying file
     * @throws IOException
     */
    @BeforeEach
    public void setupCupboardFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        testNeeds = new Need[3];
        testNeeds[0] = new Need(99,"Toilet Paper",100,10.00);
        testNeeds[1] = new Need(100,"Paper Plates",50,5.00);
        testNeeds[2] = new Need(101,"Paper Platters",50,5.00);

        // When the object mapper is supposed to read from the file
        // the mock object mapper will return the needs array above
        when(mockObjectMapper
            .readValue(new File("doesnt_matter.txt"),Need[].class))
                .thenReturn(testNeeds);
        cupboardFileDAO = new CupboardFileDAO("doesnt_matter.txt",mockObjectMapper);
    }

    @Test
    public void testGetNeeds1() {
        // Invoke
        Need[] cupboard = cupboardFileDAO.getNeeds();

        // Analyze
        assertEquals(cupboard.length,testNeeds.length);
        for (int i = 0; i < testNeeds.length;++i)
            assertEquals(cupboard[i],testNeeds[i]);
    }

    @Test
    public void testFindNeeds1() {
        // Invoke
        Need[] cupboard = cupboardFileDAO.findNeeds("la");

        // Analyze
        assertEquals(cupboard.length,2);
        assertEquals(cupboard[0],testNeeds[1]);
        assertEquals(cupboard[1],testNeeds[2]);
    }

    public void testFindNeeds2() {
        // Invoke
        Need[] cupboard = cupboardFileDAO.findNeeds("bh");

        // Analyze
        assertEquals(cupboard.length,0);
    }

    public void testFindNeeds3() {
        // Invoke
        Need[] cupboard = cupboardFileDAO.findNeeds("oi");

        // Analyze
        assertEquals(cupboard.length,2);
        assertEquals(cupboard[0],testNeeds[0]);
    }

    @Test
    public void testGetNeed1() {
        // Invoke
        Need need = cupboardFileDAO.getNeed(99);

        // Analzye
        assertEquals(need,testNeeds[0]);
    }

    @Test
    public void testDeleteNeed1() {
        // Invoke
        boolean result = assertDoesNotThrow(() -> cupboardFileDAO.deleteNeed(99),
                            "Unexpected exception thrown");

        // Analzye
        assertEquals(result,true);
        // We check the internal tree map size against the length
        // of the test need array - 1 (because of the delete)
        // Because need attribute of NeedFileDAO is package private
        // we can access it directly
        assertEquals(cupboardFileDAO.cupboard.size(),testNeeds.length-1);
    }
    public void testDeleteNeed2() {
        // Invoke
        boolean result = assertDoesNotThrow(() -> cupboardFileDAO.deleteNeed(100),
                            "Unexpected exception thrown");

        // Analzye
        assertEquals(result,true);
        // We check the internal tree map size against the length
        // of the test need array - 1 (because of the delete)
        // Because need attribute of NeedFileDAO is package private
        // we can access it directly
        assertEquals(cupboardFileDAO.cupboard.size(),testNeeds.length-2);
    }
    public void testDeleteNeed3() {
        // Invoke
        boolean result = assertDoesNotThrow(() -> cupboardFileDAO.deleteNeed(101),
                            "Unexpected exception thrown");

        // Analzye
        assertEquals(result,true);
        // We check the internal tree map size against the length
        // of the test need array - 1 (because of the delete)
        // Because need attribute of NeedFileDAO is package private
        // we can access it directly
        assertEquals(cupboardFileDAO.cupboard.size(),testNeeds.length-3);
    }

    @Test
    public void testCreateNeed1() {
        // Setup
        Need need = new Need(102, "Pencils", 1000, 0.50);

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.createNeed(need),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);
        Need actual = cupboardFileDAO.getNeed(need.getId());
        assertEquals(actual.getId(),need.getId());
        assertEquals(actual.getName(),need.getName());
        assertEquals(actual.getQuantity(),need.getQuantity());
        assertEquals(actual.getCost(),need.getCost());
    }

    public void testCreateNeed2() {
        // Setup
        Need need = new Need(103, "Lamps", 1000, 1);

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.createNeed(need),
                                "Unexpected exception thrown");
        // Analyze
        assertNotNull(result);
        Need actual = cupboardFileDAO.getNeed(need.getId());
        assertEquals(actual.getId(),need.getId());
        assertEquals(actual.getName(),need.getName());
        assertEquals(actual.getQuantity(),need.getQuantity());
        assertEquals(actual.getCost(),need.getCost());
    }

    public void testCreateNeed3() {
        // Setup
        Need need = new Need(104, "Mics", 1000, 2);

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.createNeed(need),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);
        Need actual = cupboardFileDAO.getNeed(need.getId());
        assertEquals(actual.getId(),need.getId());
        assertEquals(actual.getName(),need.getName());
        assertEquals(actual.getQuantity(),need.getQuantity());
        assertEquals(actual.getCost(),need.getCost());
    }

    @Test
    public void testGetNeeds3() {
        // Invoke
        Need[] cupboard = cupboardFileDAO.getNeeds();

        // Analyze
        assertEquals(cupboard.length,testNeeds.length);
        for (int i = 0; i < testNeeds.length;++i)
            assertEquals(cupboard[i],testNeeds[i]);
    }

    @Test
    public void testGetNeed3() {
        // Invoke
        Need need = cupboardFileDAO.getNeed(102);

        // Analzye
        assertEquals(null, need);
    }

    @Test
    public void testUpdateNeed1() {
        // Setup
        Need need = new Need(99, "Pens", 1000, 0.75);

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.updateNeed(need),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);
        Need actual = cupboardFileDAO.getNeed(need.getId());
        assertEquals(actual,need);
    }

    public void testUpdateNeed2() {
        // Setup
        Need need = new Need(103, "Lights", 1000, 0.75);

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.updateNeed(need),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);
        Need actual = cupboardFileDAO.getNeed(need.getId());
        assertEquals(actual,need);
    }

    public void testUpdateNeed3() {
        // Setup
        Need need = new Need(102, "Pens", 1000, 0.50);

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.updateNeed(need),
                                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);
        Need actual = cupboardFileDAO.getNeed(need.getId());
        assertEquals(actual,need);
    }

    @Test
    public void testSaveException() throws IOException{
        doThrow(new IOException())
            .when(mockObjectMapper)
                .writeValue(any(File.class),any(Need[].class));

        Need need = new Need(102, "Q-Tips", 500, 0.25);

        assertThrows(IOException.class,
                        () -> cupboardFileDAO.createNeed(need),
                        "IOException not thrown");
    }

    @Test
    public void testGetNeedNotFound() {
        // Invoke
        Need need = cupboardFileDAO.getNeed(98);

        // Analyze
        assertEquals(need,null);
    }

    @Test
    public void testDeleteNeedNotFound() {
        // Invoke
        boolean result = assertDoesNotThrow(() -> cupboardFileDAO.deleteNeed(98),
                                                "Unexpected exception thrown");

        // Analyze
        assertEquals(result,false);
        assertEquals(cupboardFileDAO.cupboard.size(),testNeeds.length);
    }

    @Test
    public void testUpdateNeedNotFound() {
        // Setup
        Need need = new Need(98, "Steak", 50, 15.00);

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.updateNeed(need),
                                                "Unexpected exception thrown");

        // Analyze
        assertNull(result);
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
                        () -> new CupboardFileDAO("doesnt_matter.txt",mockObjectMapper),
                        "IOException not thrown");
    }

    @Test
    public void testCheckout() {
        // Setup
        Need need = new Need(99, "Toilet Paper", 100, 10.00);
        cupboardFileDAO.cupboard.put(99, need);

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.checkoutNeed(need),
                            "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);
    }

    @Test
    public void testCheckoutNotFound() {
        // Setup
        Need need = new Need(98, "Toilet Paper", 100, 10.00);

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.checkoutNeed(need),
                            "Unexpected exception thrown");

        // Analyze
        assertNull(result);
    }
}