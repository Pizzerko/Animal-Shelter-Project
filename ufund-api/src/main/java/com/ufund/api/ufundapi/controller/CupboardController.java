package com.ufund.api.ufundapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.ufund.api.ufundapi.persistence.CupboardDAO;
import com.ufund.api.ufundapi.model.Cupboard;
import com.ufund.api.ufundapi.model.Need;

/**
 * Handles the REST API requests for the Cupboard resource
 * <p>
 * {@literal @}RestController Spring annotation identifies this class as a REST API
 * method handler to the Spring framework
 * 
 * @author SWEN Faculty
 */

 @RestController
 @RequestMapping("heroes")
 public class CupboardController {
     private static final Logger LOG = Logger.getLogger(CupboardController.class.getName());
     private CupboardDAO cupboardDao;
 
     /**
      * Creates a REST API controller to reponds to requests
      * 
      * @param cupboardDao The {@link CupboardDAO Cupboard Data Access Object} to perform CRUD operations
      * <br>
      * This dependency is injected by the Spring Framework
      */
     public CupboardController(CupboardDAO cupboardDAO) {
         this.cupboardDao = cupboardDAO;
     }
 
     /**
      * Responds to the GET request for a {@linkplain Cupboard hero} for the given id
      * 
      * @param id The id used to locate the {@link Cupboard hero}
      * 
      * @return ResponseEntity with {@link Cupboard hero} object and HTTP status of OK if found<br>
      * ResponseEntity with HTTP status of NOT_FOUND if not found<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      */
     @GetMapping("/{id}")
     public ResponseEntity<Cupboard> getHero(@PathVariable int id) {
         LOG.info("GET /heroes/" + id);
 
         try {
             Cupboard hero = heroDao.getHero(id);
             if (hero != null)
                 return new ResponseEntity<Cupboard>(hero,HttpStatus.OK);
             else
                 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }
         catch(IOException e) {
             LOG.log(Level.SEVERE,e.getLocalizedMessage());
             return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
         }
     }
 
     /**
      * Responds to the GET request for all {@linkplain Cupboard heroes}
      * 
      * @return ResponseEntity with array of {@link Cupboard hero} objects (may be empty) and
      * HTTP status of OK<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      */
     @GetMapping("")
     public ResponseEntity<Cupboard[]> getHeroes() {
         LOG.info("GET /heroes");
 
         try {
             Cupboard[] heroes = heroDao.getHeroes();
             return new ResponseEntity<Cupboard[]>(heroes,HttpStatus.OK);
         }
         catch(IOException e) {
             LOG.log(Level.SEVERE,e.getLocalizedMessage());
             return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
         }
     }
 
     /**
      * Responds to the GET request for all {@linkplain Need needs} whose name contains
      * the text in name
      * 
      * @param name The name parameter which contains the text used to find the {@link Need needs}
      * 
      * @return ResponseEntity with array of {@link Need needs} objects (may be empty) and
      * HTTP status of OK<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      * <p>
      * Example: Find all needs that contain the text "paper"
      * GET http://localhost:8080/heroes/?name=paper
      */
     @GetMapping("/")
     public ResponseEntity<Need[]> searchNeeds(@RequestParam String name) {
         LOG.info("GET /heroes/?name="+name);
 
         // Replace below with your implementation
         try {
             Need[] needs = cupboardDao.findNeeds(name);
             return new ResponseEntity<Need[]>(needs,HttpStatus.OK);
         }
         catch(IOException e) {
             LOG.log(Level.SEVERE,e.getLocalizedMessage());
             return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
         }
     }
 
     /**
      * Creates a {@linkplain Cupboard hero} with the provided hero object
      * 
      * @param hero - The {@link Cupboard hero} to create
      * 
      * @return ResponseEntity with created {@link Cupboard hero} object and HTTP status of CREATED<br>
      * ResponseEntity with HTTP status of CONFLICT if {@link Cupboard hero} object already exists<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      */
     @PostMapping("")
     public ResponseEntity<Cupboard> createHero(@RequestBody Cupboard hero) {
         LOG.info("POST /heroes " + hero);
 
         // Replace below with your implementation
         try {
             Cupboard newHero = heroDao.createHero(hero);
             return new ResponseEntity<Cupboard>(newHero,HttpStatus.OK);
         }
         catch(IOException e) {
             LOG.log(Level.SEVERE,e.getLocalizedMessage());
             return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
         }
     }
 
     /**
      * Updates the {@linkplain Cupboard hero} with the provided {@linkplain Cupboard hero} object, if it exists
      * 
      * @param hero The {@link Cupboard hero} to update
      * 
      * @return ResponseEntity with updated {@link Cupboard hero} object and HTTP status of OK if updated<br>
      * ResponseEntity with HTTP status of NOT_FOUND if not found<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      */
     @PutMapping("")
     public ResponseEntity<Cupboard> updateHero(@RequestBody Cupboard hero) {
         LOG.info("PUT /heroes " + hero);
 
         // Replace below with your implementation
         try {
             if (heroDao.updateHero(hero) != null)
                 return new ResponseEntity<Cupboard>(hero,HttpStatus.OK);
             else
                 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }
         catch(IOException e) {
             LOG.log(Level.SEVERE,e.getLocalizedMessage());
             return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
         }
     }
 
     /**
      * Deletes a {@linkplain Cupboard hero} with the given id
      * 
      * @param id The id of the {@link Cupboard hero} to deleted
      * 
      * @return ResponseEntity HTTP status of OK if deleted<br>
      * ResponseEntity with HTTP status of NOT_FOUND if not found<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      */
     @DeleteMapping("/{id}")
     public ResponseEntity<Cupboard> deleteHero(@PathVariable int id) {
         LOG.info("DELETE /heroes/" + id);
 
         try {
             if (heroDao.deleteHero(id))
                 return new ResponseEntity<>(HttpStatus.OK);
             else
                 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }
         catch(IOException e) {
             LOG.log(Level.SEVERE,e.getLocalizedMessage());
             return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
         }
     }
 }
 