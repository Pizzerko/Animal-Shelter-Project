package com.ufund.api.ufundapi.model;

import java.util.logging.Logger;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * Represents a Cupboard entity
 * 
 * @author SWEN Faculty
 */
public class Cupboard {
    private static final Logger LOG = Logger.getLogger(Cupboard.class.getName());

    // Package private for tests
    static final String STRING_FORMAT = "Cupboard [id=%d, name=%s]";

    @JsonProperty("id") private int id;
    @JsonProperty("name") private String name;
    @JsonProperty("need") private Need[] need;

    /**
     * Create a Cupboard with the given id and name
     * @param id The id of the Cupboard
     * @param name The name of the Cupboard
     * @param need The list of needs in the Cupboard
     * {@literal @}JsonProperty is used in serialization and deserialization
     * of the JSON object to the Java object in mapping the fields.  If a field
     * is not provided in the JSON object, the Java field gets the default Java
     * value, i.e. 0 for int
     */
    public Cupboard(@JsonProperty("id") int id, @JsonProperty("name") String name, @JsonProperty("need") Need[] need) {
        this.id = id;
        this.name = name;
        this.need = need;
    }

    /**
     * Retrieves the id of the Cupboard
     * @return The id of the Cupboard
     */
    public int getId() {return id;}

    /**
     * Sets the name of the Cupboard - necessary for JSON object to Java object deserialization
     * @param name The name of the Cupboard
     */
    public void setName(String name) {this.name = name;}

    /**
     * Retrieves the name of the Cupboard
     * @return The name of the Cupboard
     */
    public String getName() {return name;}

    /**
     * Retrieves the name of the Need
     * @return The name of the Need
     */
    public Need[] getNeed() {
        return need;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT,id,name);
    }
}