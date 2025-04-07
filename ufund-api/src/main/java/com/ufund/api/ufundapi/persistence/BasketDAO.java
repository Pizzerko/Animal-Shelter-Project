package com.ufund.api.ufundapi.persistence;

import java.io.IOException;
import com.ufund.api.ufundapi.model.Need;

/**
 * Defines the interface for Cupboard object persistence
 * 
 * @author Team 9 (Courtesy of: SWEN Faculty)
 */
public interface BasketDAO {
    /**
     * Adds a {@linkplain Need Need} with the given id
     * 
     * @param id The id of the {@link Need Need}
     * 
     * @return true if the {@link Need Need} was added
     * <br>
     * false if Need with the given id was not added
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    boolean addNeed(String username, int id, int num) throws IOException;
    
    /**
     * Deletes a {@linkplain Need Need} with the given id
     * 
     * @param id The id of the {@link Need Need}
     * 
     * @return true if the {@link Need Need} was deleted
     * <br>
     * false if Need with the given id does not exist
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    boolean deleteNeed(String username, int id) throws IOException;

    /**
     * Retrieves all {@linkplain Need needs}
     * 
     * @return An array of {@link Need need} objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need[] getNeeds(String username) throws IOException;

    void deleteAllNeeds(String username) throws IOException;
}
