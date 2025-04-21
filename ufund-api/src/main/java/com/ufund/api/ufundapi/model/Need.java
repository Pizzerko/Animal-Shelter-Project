package com.ufund.api.ufundapi.model;

import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Defines the class for the Need object model
 * 
 * @author Team 9
 */
public class Need {
    
    static final String STRING_FORMAT = "Cupboard [id=%d, name=%s]";

    @JsonProperty("id") private int id;
    @JsonProperty("name") private String name;
    @JsonProperty("quantity") private int quantity;
    @JsonProperty("cost") private double cost;
    
    /**
     * Creates a Need Object
     * 
     * @param id The id of the Need
     * @param name The name of the Need
     * @param quantity The quantity of the Need
     * @param cost The cost of the Need
     * 
     */
    public Need(@JsonProperty("id") int id, @JsonProperty("name") String name, @JsonProperty("quantity") int quantity, @JsonProperty("cost") double cost) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.cost = cost;
    }

    /**
     * Gets the need's id
     * 
     * @return the need's id
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the need's cost
     * 
     * @return the need's cost
     */
    public double getCost() {
        return cost;
    }

    /**
     * Gets the need's quantity
     * 
     * @return the need's quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Gets the need's name
     * 
     * @return the need's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the need's cost
     * 
     * @param cost The need's cost
     */
    public void setCost(double cost) {
        this.cost = cost;
    }

    /**
     * Sets the need's name
     * 
     * @param name The need's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the need's quantity
     * 
     * @param The need's quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Turns the need's information into a String
     * 
     * @return A string version of the need's information
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT, id, name, quantity, cost);
    }
}
