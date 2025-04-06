package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.UserLogin;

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
    private Map<String, Map<Integer, Need>> userBaskets;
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
    @Autowired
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
    private Need[] getNeedsArray(String username) {
        Map<Integer, Need> basket = userBaskets.get(username);
        if (basket == null) {
            return new Need[0];
        }
        return basket.values().toArray(new Need[0]);
    }

    /**
     * Generates an array of {@linkplain Need needs} from the tree map for any
     * {@linkplain Need needs} that contains the text specified by containsText
     * <br>
     * If containsText is null, the array contains all of the {@linkplain Need needs}
     * in the tree map
     * 
     * @return  The array of {@link Need needs}, may be empty
     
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
    } */

    /**
     * Saves the {@linkplain Need needs} from the map into the file as an array of JSON objects
     * 
     * @return true if the {@link Need needs} were written successfully
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        objectMapper.writeValue(new File(filename), userBaskets);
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
    private void load() throws IOException {
        File file = new File(filename);
        if (file.exists()) {
            userBaskets = objectMapper.readValue(file, new TypeReference<TreeMap<String, Map<Integer, Need>>>() {});
        } else {
            userBaskets = new TreeMap<>(); // Initialize an empty map if the file doesn't exist
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public boolean addNeed(String username, int id, int num) throws IOException {
        synchronized(userBaskets) {
            Map<Integer, Need> basket = userBaskets.computeIfAbsent(username, k -> new TreeMap<>());
            Need cupboardNeed = cupboardFileDAO.getNeed(id);
            if(cupboardNeed == null) {
                return false;
            }

            if(basket.containsKey(id)) {
                Need existingNeed = basket.get(id);
                existingNeed.setQuantity(existingNeed.getQuantity() + num);
            } else {
                basket.put(id, new Need(cupboardNeed.getId(), cupboardNeed.getName(), num, cupboardNeed.getCost()));
            }
            return save();
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public boolean deleteNeed(String username, int id) throws IOException {
        synchronized(userBaskets) {
            Map<Integer, Need> basket = userBaskets.get(username);
            if (basket != null && basket.containsKey(id)) {
                basket.remove(id);
                return save();
            }
            return false;
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public Need[] getNeeds(String username) {
        synchronized(userBaskets) {
            return getNeedsArray(username);
        }
    }

    @Override
    public void deleteAllNeeds(String username) throws IOException {
        synchronized(userBaskets) {
            userBaskets.remove(username);
            save();
        }
    }
}
