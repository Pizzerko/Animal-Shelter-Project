package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * The unit test suite for the Need class
 * 
 * @author Team 9
 */
@Tag("Model-tier")
public class NeedTest {
    @Test
    public void testCtor() {
        //First Test Case
        int expected_id1 = 21;
        String expected_name1 = "Paper Towels";
        int expected_quantity1 = 100;
        double expected_cost1 = 10.00;

        Need need1 = new Need(expected_id1,expected_name1, expected_quantity1, expected_cost1);

        assertEquals(expected_id1,need1.getId());
        assertEquals(expected_name1,need1.getName());
        assertEquals(expected_quantity1,need1.getQuantity());
        assertEquals(expected_cost1,need1.getCost());


        //Second Test Case
        int expected_id2 = 22;
        String expected_name2 = "Tissues";
        int expected_quantity2 = 80;
        double expected_cost2 = 5.00;
      
        Need need2 = new Need(expected_id2,expected_name2, expected_quantity2, expected_cost2);

        assertEquals(expected_id2,need2.getId());
        assertEquals(expected_name2,need2.getName());
        assertEquals(expected_quantity2,need2.getQuantity());
        assertEquals(expected_cost2,need2.getCost());


        //Third Test Case
        int expected_id3 = 23;
        String expected_name3 = "Water";
        int expected_quantity3 = 10;
        double expected_cost3 = 2.00;

        Need need3 = new Need(expected_id3,expected_name3, expected_quantity3, expected_cost3);

        assertEquals(expected_id3,need3.getId());
        assertEquals(expected_name3,need3.getName());
        assertEquals(expected_quantity3,need3.getQuantity());
        assertEquals(expected_cost3,need3.getCost());
    }

    @Test
    public void testName() {
        //First Test Case
        int id1 = 21;
        String name1 = "Paper Towels";
        int quantity1 = 100;
        double cost1 = 10.00;
        Need need1 = new Need(id1, name1, quantity1, cost1);
        
        String expected_name1 = "Paper";

        need1.setName(expected_name1);

        assertEquals(expected_name1,need1.getName());


        //Second Test Case
        int id2 = 22;
        String name2 = "Tissues";
        int quantity2 = 80;
        double cost2 = 5.00;
        Need need2 = new Need(id2, name2, quantity2, cost2);
        
        String expected_name2 = "Napkins";

        need2.setName(expected_name2);

        assertEquals(expected_name2,need2.getName());


        //Third Test Case
        int id3 = 23;
        String name3 = "Water";
        int quantity3 = 10;
        double cost3 = 2.00;
        Need need3 = new Need(id3, name3, quantity3, cost3);
        
        String expected_name3 = "Sparkling Water";

        need3.setName(expected_name3);

        assertEquals(expected_name3,need3.getName());
    }

    @Test
    public void testCost() {
        //First Test Case
        int id1 = 21;
        String name1 = "Paper Towels";
        int quantity1 = 100;
        double cost1 = 10.00;
        Need need1 = new Need(id1, name1, quantity1, cost1);
        
        Double expected_cost1 = 15.00;

        need1.setCost(expected_cost1);

        assertEquals(expected_cost1, need1.getCost());


        //Second Test Case
        int id2 = 22;
        String name2 = "Tissues";
        int quantity2 = 80;
        double cost2 = 5.00;
        Need need2 = new Need(id2, name2, quantity2, cost2);
        
        Double expected_cost2 = 8.00;

        need2.setCost(expected_cost2);

        assertEquals(expected_cost2, need2.getCost());


        //Third Test Case
        int id3 = 23;
        String name3 = "Water";
        int quantity3 = 10;
        double cost3 = 2.00;
        Need need3 = new Need(id3, name3, quantity3, cost3);
        
        Double expected_cost3 = 3.50;

        need3.setCost(expected_cost3);

        assertEquals(expected_cost3, need3.getCost());
    }

    @Test
    public void testQuantity() {
       //First Test Case
       int id1 = 21;
       String name1 = "Paper Towels";
       int quantity1 = 100;
       double cost1 = 10.00;
       Need need1 = new Need(id1, name1, quantity1, cost1);
       
       int expected_quantity1 = 200;

       need1.setQuantity(expected_quantity1);

       assertEquals(expected_quantity1, need1.getQuantity());


       //Second Test Case
       int id2 = 22;
       String name2 = "Tissues";
       int quantity2 = 80;
       double cost2 = 5.00;
       Need need2 = new Need(id2, name2, quantity2, cost2);
       
       int expected_quantity2 = 120;

       need2.setQuantity(expected_quantity2);

       assertEquals(expected_quantity2, need2.getQuantity());


       //Third Test Case
       int id3 = 23;
       String name3 = "Water";
       int quantity3 = 10;
       double cost3 = 2.00;
       Need need3 = new Need(id3, name3, quantity3, cost3);
       
       int expected_quantity3 = 35;

       need3.setQuantity(expected_quantity3);

       assertEquals(expected_quantity3, need3.getQuantity());
    }


    @Test
    public void testToString() {
        //First Test Case
        int id1 = 21;
        String name1 = "Paper Towels";
        int quantity1 = 100;
        double cost1 = 10.00;
        String expected_string1 = String.format(Need.STRING_FORMAT, id1, name1, quantity1, cost1);
        Need need1 = new Need(id1, name1, quantity1, cost1);

        String actual_string1 = need1.toString();

        assertEquals(expected_string1, actual_string1);


        //Second Test Case
        int id2 = 22;
        String name2 = "Tissues";
        int quantity2 = 80;
        double cost2 = 5.00;
        String expected_string2 = String.format(Need.STRING_FORMAT, id2, name2, quantity2, cost2);
        Need need2 = new Need(id2, name2, quantity2, cost2);

        String actual_string2 = need2.toString();

        assertEquals(expected_string2, actual_string2);


        //Third Test Case
        int id3 = 23;
        String name3 = "Water";
        int quantity3 = 10;
        double cost3 = 2.00;
        String expected_string3 = String.format(Need.STRING_FORMAT, id3, name3, quantity3, cost3);
        Need need3 = new Need(id3, name3, quantity3, cost3);

        String actual_string3 = need3.toString();

        assertEquals(expected_string3, actual_string3);
    }
}