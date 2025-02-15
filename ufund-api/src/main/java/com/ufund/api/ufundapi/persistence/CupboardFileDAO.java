package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ufund.api.ufundapi.model.Cupboard;
import com.ufund.api.ufundapi.model.Need;

/**
 * Implements the functionality for JSON file-based peristance for Heroes
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of this
 * class and injects the instance into other classes as needed
 * 
 * @author SWEN Faculty
 */
@Component
public class CupboardFileDAO implements CupboardDAO {
    private static final Logger LOG = Logger.getLogger(CupboardFileDAO.class.getName());
    Map<Integer,Cupboard> cupboards;   // Provides a local cache of the hero objects
                                // so that we don't need to read from the file
                                // each time
    private ObjectMapper objectMapper;  // Provides conversion between Cupboard
                                        // objects and JSON text format written
                                        // to the file
    private static int nextId;  // The next Id to assign to a new hero
    private String filename;    // Filename to read from and write to

    /**
     * Creates a Cupboard File Data Access Object
     * 
     * @param filename Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization and deserialization
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    public CupboardFileDAO(@Value("${heroes.file}") String filename,ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load();  // load the heroes from the file
    }

    /**
     * Generates the next id for a new {@linkplain Cupboard hero}
     * 
     * @return The next id
     */
    private synchronized static int nextId() {
        int id = nextId;
        ++nextId;
        return id;
    }

    /**
     * Generates an array of {@linkplain Cupboard heroes} from the tree map
     * 
     * @return  The array of {@link Cupboard heroes}, may be empty
     */
    private Need[] getNeedsArray() {
        // originally named getHeroesArray, renamed to getNeedsArray
        return getNeedsArray(null);
    }

    /**
     * Generates an array of {@linkplain Cupboard heroes} from the tree map for any
     * {@linkplain Cupboard heroes} that contains the text specified by containsText
     * <br>
     * If containsText is null, the array contains all of the {@linkplain Cupboard heroes}
     * in the tree map
     * 
     * @return  The array of {@link Cupboard heroes}, may be empty
     */
    private Need[] getNeedsArray(String containsText) { // if containsText == null, no filter
        // originally named getHeroesArray, renamed to getNeedsArray
        ArrayList<Cupboard> heroArrayList = new ArrayList<>();

        for (Cupboard hero : heroes.values()) {
            if (containsText == null || hero.getName().contains(containsText)) {
                heroArrayList.add(hero);
            }
        }

        Cupboard[] heroArray = new Cupboard[heroArrayList.size()];
        heroArrayList.toArray(heroArray);
        return heroArray;
    }

    /**
     * Saves the {@linkplain Cupboard heroes} from the map into the file as an array of JSON objects
     * 
     * @return true if the {@link Cupboard heroes} were written successfully
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        Cupboard[] heroArray = getHeroesArray();

        // Serializes the Java Objects to JSON objects into the file
        // writeValue will thrown an IOException if there is an issue
        // with the file or reading from the file
        objectMapper.writeValue(new File(filename),heroArray);
        return true;
    }

    /**
     * Loads {@linkplain Cupboard heroes} from the JSON file into the map
     * <br>
     * Also sets next id to one more than the greatest id found in the file
     * 
     * @return true if the file was read successfully
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        heroes = new TreeMap<>();
        nextId = 0;

        // Deserializes the JSON objects from the file into an array of heroes
        // readValue will throw an IOException if there's an issue with the file
        // or reading from the file
        Cupboard[] heroArray = objectMapper.readValue(new File(filename),Cupboard[].class);

        // Add each hero to the tree map and keep track of the greatest id
        for (Cupboard hero : heroArray) {
            heroes.put(hero.getId(),hero);
            if (hero.getId() > nextId)
                nextId = hero.getId();
        }
        // Make the next id one greater than the maximum from the file
        ++nextId;
        return true;
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public Cupboard[] getHeroes() {
        synchronized(heroes) {
            return getHeroesArray();
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public Need[] findNeeds(String containsText) {
        synchronized(cupboards) {
            return getNeedsArray(containsText);
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public Cupboard getHero(int id) {
        synchronized(heroes) {
            if (heroes.containsKey(id))
                return heroes.get(id);
            else
                return null;
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public Cupboard createHero(Cupboard hero) throws IOException {
        synchronized(heroes) {
            // We create a new hero object because the id field is immutable
            // and we need to assign the next unique id
            Cupboard newHero = new Cupboard(nextId(),hero.getName());
            heroes.put(newHero.getId(),newHero);
            save(); // may throw an IOException
            return newHero;
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public Cupboard updateHero(Cupboard hero) throws IOException {
        synchronized(heroes) {
            if (heroes.containsKey(hero.getId()) == false)
                return null;  // hero does not exist

            heroes.put(hero.getId(),hero);
            save(); // may throw an IOException
            return hero;
        }
    }

    /**
    ** {@inheritDoc}
     */
    @Override
    public boolean deleteHero(int id) throws IOException {
        synchronized(heroes) {
            if (heroes.containsKey(id)) {
                heroes.remove(id);
                return save();
            }
            else
                return false;
        }
    }
}
