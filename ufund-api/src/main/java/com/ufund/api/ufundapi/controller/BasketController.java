package com.ufund.api.ufundapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.ufund.api.ufundapi.persistence.BasketDAO;
import com.ufund.api.ufundapi.model.Need;

/**
 * Handles the REST API requests for the Basket resource
 * <p>
 * {@literal @}RestController Spring annotation identifies this class as a REST API
 * method handler to the Spring framework
 * 
 * @author SWEN Faculty
 */

 @RestController
 @RequestMapping("/basket")
 public class BasketController {
     private static final Logger LOG = Logger.getLogger(BasketController.class.getName());
     private BasketDAO basketDao;

 
     /**
      * Creates a REST API controller to reponds to requests
      * 
      * @param basketDao The {@link BasketDAO Basket Data Access Object} to perform CRUD operations
      * <br>
      * This dependency is injected by the Spring Framework
      */
    @Autowired
     public BasketController(BasketDAO basketDAO) {
         this.basketDao = basketDAO;
     }
 
     /**
      * Adds the {@linkplain Need need} with the provided {@linkplain Need need} object, if it exists
      * 
      * @param need The {@link Need need} to be added
      * 
      * @return ResponseEntity with the added {@link Need need} object and HTTP status of OK if added<br>
      * ResponseEntity with HTTP status of NOT_FOUND if not found<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      */
     @PutMapping("/{username}/{id}")
     public ResponseEntity<Need> addNeed(@PathVariable String username, @PathVariable int id, @RequestParam int num) {
        String.format("PUT /basket/%s/%d", username, id);

         try {
             if(basketDao.addNeed(username, id, num)) {
                 return new ResponseEntity<>(HttpStatus.OK);
             }
             else {
                 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
             }
         }
         catch(IOException e) {
             LOG.log(Level.SEVERE,e.getLocalizedMessage());
             return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
         }
     }
 
     /**
      * Deletes a {@linkplain Need need} with the given id
      * 
      * @param id The id of the {@link Need need} to deleted
      * 
      * @return ResponseEntity HTTP status of OK if deleted<br>
      * ResponseEntity with HTTP status of NOT_FOUND if not found<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      */
     @DeleteMapping("/{username}/{id}")
     public ResponseEntity<Need> deleteNeed(@PathVariable String username, @PathVariable int id) {
        LOG.info(String.format("DELETE /basket/%s/%d", username, id));
 
         try {
             if(basketDao.deleteNeed(username, id)) {
                 return new ResponseEntity<>(HttpStatus.OK);
             }
             else {
                 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
             }
         }
         catch(IOException e) {
             LOG.log(Level.SEVERE,e.getLocalizedMessage());
             return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
         }
     }

          /**
      * Responds to the GET request for all {@linkplain Need needs}
      * 
      * @return ResponseEntity with array of {@link Need need} objects (may be empty) and
      * HTTP status of OK<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      */
      @GetMapping("/{username}")
      public ResponseEntity<Need[]> getNeeds(@PathVariable String username) {
          LOG.info("GET /needs");
  
          try {
              Need[] needs = basketDao.getNeeds(username);
              return new ResponseEntity<Need[]>(needs,HttpStatus.OK);
          }
          catch(IOException e) {
              LOG.log(Level.SEVERE,e.getLocalizedMessage());
              return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
          }
      }

      /**
      * Deletes all {@linkplain Need need}
      * 
      * @param username The username of the user whose basket needs to be emptied
      * 
      * @return ResponseEntity HTTP status of OK if deleted<br>
      * ResponseEntity with HTTP status of NOT_FOUND if not found<br>
      * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
      */
      @DeleteMapping("/{username}/deleteAll")
      public ResponseEntity<Need[]> deleteAllNeeds(@PathVariable String username) {
        LOG.info(String.format("DELETE /basket/%s/deleteAll", username));
          try {
              basketDao.deleteAllNeeds(username);
              return new ResponseEntity<>(HttpStatus.OK);
          }
          catch(IOException e) {
              LOG.log(Level.SEVERE,e.getLocalizedMessage());
              return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
          }
      }
 }
 