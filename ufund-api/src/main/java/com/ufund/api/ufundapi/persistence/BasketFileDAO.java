package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;

/**
 * Implements the functionality for JSON file-based peristance for the Basket of Needs
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of this
 * class and injects the instance into other classes as needed
 * 
 * @author Team 9 (Courtesy of: SWEN Faculty)
 */
@Component
public class BasketFileDAO implements BasketDAO {
    Map<Integer, Need> basket;
    private ObjectMapper objectMapper;  
    private String filename;

    @Autowired
    private CupboardFileDAO cupboardFileDAO;

    /**
     * Creates a Basket File Data Access Object
     * 
     * @param filename Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization and deserialization
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    public BasketFileDAO(@Value("${basket.file}") String filename, ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        // this.cupboardFileDAO = cupboardFileDAO;
        load(); 
    }
    
    /**
     * Generates an array of {@linkplain Need needs} from the tree map
     * 
     * @return  The array of {@link Need needs}, may be empty
     */
    private Need[] getNeedsArray() {
        return getNeedsArray(null);
    }

    /**
     * Generates an array of {@linkplain Need needs} from the tree map for any
     * {@linkplain Need needs} that contains the text specified by containsText
     * <br>
     * If containsText is null, the array contains all of the {@linkplain Need needs}
     * in the tree map
     * 
     * @return  The array of {@link Need needs}, may be empty
     */
    private Need[] getNeedsArray(String containsText) {
        ArrayList<Need> needArrayList = new ArrayList<>();

        for(Need need : basket.values()) {
            if(containsText == null || need.getName().contains(containsText)) {
                needArrayList.add(need);
            }
        }

        Need[] needArray = new Need[needArrayList.size()];
        needArrayList.toArray(needArray);
        return needArray;
    }

    /**
     * Saves the {@linkplain Need needs} from the map into the file as an array of JSON objects
     * 
     * @return true if the {@link Need needs} were written successfully
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        Need[] needArray = getNeedsArray();

        objectMapper.writeValue(new File(filename),needArray);
        return true;
    }

    /**
     * Loads {@linkplain Need needs} from the JSON file into the map
     * <br>
     * Also sets next id to one more than the greatest id found in the file
     * 
     * @return true if the file was read successfully
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        basket = new TreeMap<>();
        Need[] needArray = objectMapper.readValue(new File(filename),Need[].class);

        for (Need need : needArray) {
            basket.put(need.getId(),need);
        }
        
        return true;
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public boolean addNeed(int id, int num) throws IOException {
        synchronized(basket) {
            Need cupboardNeed = cupboardFileDAO.getNeed(id);
            if(cupboardNeed == null) {
                return false;
            }

            if(basket.containsKey(id)) {
                Need existingNeed = basket.get(id);
                existingNeed.setQuantity(existingNeed.getQuantity() + num);
            }
            else {
                basket.put(id, new Need(cupboardNeed.getId(), cupboardNeed.getName(), 1, cupboardNeed.getCost()));
            }
            return save();
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public boolean deleteNeed(int id) throws IOException {
        synchronized(basket) {
            if(basket.containsKey(id)) {
                basket.remove(id);
                return save();
            }
            else {
                return false;
            }
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public Need[] getNeeds() {
        synchronized(basket) {
            return getNeedsArray();
        }
    }
}
