// package com.ufund.api.ufundapi.controller;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.mockito.Mockito.doThrow;
// import static org.mockito.Mockito.mock;
// import static org.mockito.Mockito.when;

// import java.io.IOException;

// import com.ufund.api.ufundapi.persistence.CupboardDAO;
// import com.ufund.api.ufundapi.model.Cupboard;
// import com.ufund.api.ufundapi.model.Need;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Tag;
// import org.junit.jupiter.api.Test;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;

// /**
//  * Test the Need Controller class
//  * 
//  * @author SWEN Faculty
//  */
// @Tag("Controller-tier")
// public class CupboardControllerTest {
//     private CupboardController cupboardController;
//     private CupboardDAO mockCupboardDAO;

//     /**
//      * Before each test, create a new CupboardController object and inject
//      * a mock Need DAO
//      */
//     @BeforeEach
//     public void setupCupboardController() {
//         mockCupboardDAO = mock(CupboardDAO.class);
//         cupboardController = new CupboardController(mockCupboardDAO);
//     }

//     @Test
//     public void testGetNeed() throws IOException {  // getNeed may throw IOException
//         // Setup
//         Need[] needArray = new Need[1];
//         needArray[0] = new Need(21, "Paper Towels", 100, 10.00);

//         Cupboard cupboard = new Cupboard(1, "Wonderful", needArray);
    
//         // When the same id is passed in, our mock Need DAO will return the Need object
//         when(mockCupboardDAO.getNeed(need.getId())).thenReturn(need);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.getNeed(need.getId());

//         // Analyze
//         assertEquals(HttpStatus.OK,response.getStatusCode());
//         assertEquals(need,response.getBody());
//     }

//     @Test
//     public void testGetNeedNotFound() throws Exception { // createNeed may throw IOException
//         // Setup
//         int needId = 99;
//         // When the same id is passed in, our mock Need DAO will return null, simulating
//         // no need found
//         when(mockCupboardDAO.getNeed(needId)).thenReturn(null);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.getNeed(needId);

//         // Analyze
//         assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
//     }

//     @Test
//     public void testGetNeedHandleException() throws Exception { // createNeed may throw IOException
//         // Setup
//         int needId = 99;
//         // When getNeed is called on the Mock Need DAO, throw an IOException
//         doThrow(new IOException()).when(mockCupboardDAO).getNeed(needId);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.getNeed(needId);

//         // Analyze
//         assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
//     }

//     /*****************************************************************
//      * The following tests will fail until all CupboardController methods
//      * are implemented.
//      ****************************************************************/

//     @Test
//     public void testCreateNeed() throws IOException {  // createNeed may throw IOException
//         // Setup
//         Cupboard need = new Cup(99,"Wi-Fire");
//         // when createNeed is called, return true simulating successful
//         // creation and save
//         when(mockCupboardDAO.createNeed(need)).thenReturn(need);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.createNeed(need);

//         // Analyze
//         assertEquals(HttpStatus.CREATED,response.getStatusCode());
//         assertEquals(need,response.getBody());
//     }

//     @Test
//     public void testCreateNeedFailed() throws IOException {  // createNeed may throw IOException
//         // Setup
//         Need need = new Need(99,"Bolt");
//         // when createNeed is called, return false simulating failed
//         // creation and save
//         when(mockCupboardDAO.createNeed(need)).thenReturn(null);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.createNeed(need);

//         // Analyze
//         assertEquals(HttpStatus.CONFLICT,response.getStatusCode());
//     }

//     @Test
//     public void testCreateNeedHandleException() throws IOException {  // createNeed may throw IOException
//         // Setup
//         Need need = new Need(99,"Ice Gladiator");

//         // When createNeed is called on the Mock Need DAO, throw an IOException
//         doThrow(new IOException()).when(mockCupboardDAO).createNeed(need);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.createNeed(need);

//         // Analyze
//         assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
//     }

//     @Test
//     public void testUpdateNeed() throws IOException { // updateNeed may throw IOException
//         // Setup
//         Need need = new Need(99,"Wi-Fire");
//         // when updateNeed is called, return true simulating successful
//         // update and save
//         when(mockCupboardDAO.updateNeed(need)).thenReturn(need);
//         ResponseEntity<Need> response = cupboardController.updateNeed(need);
//         need.setName("Bolt");

//         // Invoke
//         response = cupboardController.updateNeed(need);

//         // Analyze
//         assertEquals(HttpStatus.OK,response.getStatusCode());
//         assertEquals(need,response.getBody());
//     }

//     @Test
//     public void testUpdateNeedFailed() throws IOException { // updateNeed may throw IOException
//         // Setup
//         Need need = new Need(99,"Galactic Agent");
//         // when updateNeed is called, return true simulating successful
//         // update and save
//         when(mockCupboardDAO.updateNeed(need)).thenReturn(null);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.updateNeed(need);

//         // Analyze
//         assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
//     }

//     @Test
//     public void testUpdateNeedHandleException() throws IOException { // updateNeed may throw IOException
//         // Setup
//         Need need = new Need(99,"Galactic Agent");
//         // When updateNeed is called on the Mock Need DAO, throw an IOException
//         doThrow(new IOException()).when(mockCupboardDAO).updateNeed(need);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.updateNeed(need);

//         // Analyze
//         assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
//     }

//     @Test
//     public void testGetNeedes() throws IOException { // getNeedes may throw IOException
//         // Setup
//         Need[] needes = new Need[2];
//         needes[0] = new Need(99,"Bolt");
//         needes[1] = new Need(100,"The Great Iguana");
//         // When getNeedes is called return the needes created above
//         when(mockCupboardDAO.getNeedes()).thenReturn(needes);

//         // Invoke
//         ResponseEntity<Need[]> response = cupboardController.getNeedes();

//         // Analyze
//         assertEquals(HttpStatus.OK,response.getStatusCode());
//         assertEquals(needes,response.getBody());
//     }

//     @Test
//     public void testGetNeedesHandleException() throws IOException { // getNeedes may throw IOException
//         // Setup
//         // When getNeedes is called on the Mock Need DAO, throw an IOException
//         doThrow(new IOException()).when(mockCupboardDAO).getNeedes();

//         // Invoke
//         ResponseEntity<Need[]> response = cupboardController.getNeedes();

//         // Analyze
//         assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
//     }

//     @Test
//     public void testSearchNeedes() throws IOException { // findNeedes may throw IOException
//         // Setup
//         String searchString = "la";
//         Need[] needes = new Need[2];
//         needes[0] = new Need(99,"Galactic Agent");
//         needes[1] = new Need(100,"Ice Gladiator");
//         // When findNeedes is called with the search string, return the two
//         /// needes above
//         when(mockCupboardDAO.findNeedes(searchString)).thenReturn(needes);

//         // Invoke
//         ResponseEntity<Need[]> response = cupboardController.searchNeedes(searchString);

//         // Analyze
//         assertEquals(HttpStatus.OK,response.getStatusCode());
//         assertEquals(needes,response.getBody());
//     }

//     @Test
//     public void testSearchNeedesHandleException() throws IOException { // findNeedes may throw IOException
//         // Setup
//         String searchString = "an";
//         // When createNeed is called on the Mock Need DAO, throw an IOException
//         doThrow(new IOException()).when(mockCupboardDAO).findNeedes(searchString);

//         // Invoke
//         ResponseEntity<Need[]> response = cupboardController.searchNeedes(searchString);

//         // Analyze
//         assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
//     }

//     @Test
//     public void testDeleteNeed() throws IOException { // deleteNeed may throw IOException
//         // Setup
//         int needId = 99;
//         // when deleteNeed is called return true, simulating successful deletion
//         when(mockCupboardDAO.deleteNeed(needId)).thenReturn(true);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.deleteNeed(needId);

//         // Analyze
//         assertEquals(HttpStatus.OK,response.getStatusCode());
//     }

//     @Test
//     public void testDeleteNeedNotFound() throws IOException { // deleteNeed may throw IOException
//         // Setup
//         int needId = 99;
//         // when deleteNeed is called return false, simulating failed deletion
//         when(mockCupboardDAO.deleteNeed(needId)).thenReturn(false);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.deleteNeed(needId);

//         // Analyze
//         assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
//     }

//     @Test
//     public void testDeleteNeedHandleException() throws IOException { // deleteNeed may throw IOException
//         // Setup
//         int needId = 99;
//         // When deleteNeed is called on the Mock Need DAO, throw an IOException
//         doThrow(new IOException()).when(mockCupboardDAO).deleteNeed(needId);

//         // Invoke
//         ResponseEntity<Need> response = cupboardController.deleteNeed(needId);

//         // Analyze
//         assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
//     }
// }
