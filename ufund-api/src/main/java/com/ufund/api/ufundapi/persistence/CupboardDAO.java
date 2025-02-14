package com.ufund.api.ufundapi.persistence;

import java.io.IOException;
import com.ufund.api.ufundapi.model.Cupboard;
import com.ufund.api.ufundapi.model.Need;

/**
 * Defines the interface for Cupboard object persistence
 * 
 * @author SWEN Faculty
 */
public interface CupboardDAO {
    /**
     * Retrieves all {@linkplain Cupboard Cupboardes}
     * 
     * @return An array of {@link Cupboard Cupboard} objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    Cupboard[] getCupboardes() throws IOException;

    /**
     * Finds all {@linkplain Cupboard Cupboardes} whose name contains the given text
     * 
     * @param containsText The text to match against
     * 
     * @return An array of {@link Cupboard Cupboardes} whose nemes contains the given text, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    Cupboard[] findCupboardes(String containsText) throws IOException;

    /**
     * Retrieves a {@linkplain Cupboard Cupboard} with the given id
     * 
     * @param id The id of the {@link Cupboard Cupboard} to get
     * 
     * @return a {@link Cupboard Cupboard} object with the matching id
     * <br>
     * null if no {@link Cupboard Cupboard} with a matching id is found
     * 
     * @throws IOException if an issue with underlying storage
     */
    Cupboard getCupboard(int id) throws IOException;

    /**
     * Creates and saves a {@linkplain Cupboard Cupboard}
     * 
     * @param Cupboard {@linkplain Cupboard Cupboard} object to be created and saved
     * <br>
     * The id of the Cupboard object is ignored and a new uniqe id is assigned
     *
     * @return new {@link Cupboard Cupboard} if successful, false otherwise 
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need createNeed(Need need) throws IOException;

    /**
     * Updates and saves a {@linkplain Cupboard Cupboard}
     * 
     * @param {@link Cupboard Cupboard} object to be updated and saved
     * 
     * @return updated {@link Cupboard Cupboard} if successful, null if
     * {@link Cupboard Cupboard} could not be found
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    Cupboard updateCupboard(Cupboard Cupboard) throws IOException;

    /**
     * Deletes a {@linkplain Cupboard Cupboard} with the given id
     * 
     * @param id The id of the {@link Cupboard Cupboard}
     * 
     * @return true if the {@link Cupboard Cupboard} was deleted
     * <br>
     * false if Cupboard with the given id does not exist
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    boolean deleteCupboard(int id) throws IOException;
}
