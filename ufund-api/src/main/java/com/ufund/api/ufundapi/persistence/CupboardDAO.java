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
     * Retrieves all {@linkplain Need needs}
     * 
     * @return An array of {@link Need need} objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need[] getNeeds() throws IOException;

    /**
     * Finds all {@linkplain Need needs} whose name contains the given text
     * 
     * @param containsText The text to match against
     * 
     * @return An array of {@link Need needs} whose nemes contains the given text, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need[] findNeeds(String containsText) throws IOException;

    /**
     * Retrieves a {@linkplain Need need} with the given id
     * 
     * @param id The id of the {@link Need need} to get
     * 
     * @return a {@link Need need} object with the matching id
     * <br>
     * null if no {@link Need need} with a matching id is found
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need getNeed(int id) throws IOException;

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
