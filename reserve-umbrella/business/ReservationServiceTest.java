package business;
   
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import data.ReservationResopsitory;
import presentation.Reservation;

import static org.junit.jupiter.api.Assertions.*;
public class ReservationServiceTest {
   private ReservationResopsitory repository;
   private ReservationService service;
   @BeforeEach
   public void setUp() {
       repository = new ReservationResopsitory();
       service = new ReservationService(repository);
   }
   
    // Tests that a valid reservation request returns no error. 
    
   @Test
   public void testValidateRequestValid() {
       String error = service.validateRequest(
               "Zainab",
               "Marassi Beach",
               "2026-12-01"
       );
       assertNull(error);
   }
   
//Tests that validateRequest returns an error message when the visitor name is blank.    
   @Test
   public void testValidateRequestBlankName() {
       String error = service.validateRequest(
               "",
               "Marassi Beach",
               "2026-12-01"
       );
       assertEquals("Visitor name is required.", error);
   }
   /**
    * to test validation with past date
    */
   @Test
   public void testValidateRequestPastDate() {
       String error = service.validateRequest(
               "Zainab",
               "Marassi Beach",
               "2020-01-01"
       );
       assertEquals(
               "The reservation date cannot be in the past.",
               error
       );
   }
   /**
    * to test validation with invalid date format
    */
   @Test
   public void testValidateRequestInvalidDateFormat() {
       String error = service.validateRequest(
               "Zainab",
               "Marassi Beach",
               "not-a-date"
       );
       assertEquals(
               "Invalid date. Use YYYY-MM-DD.",
               error
       );
   }
   /**
    * test facility prices
    */
   @Test
   public void testGetPrice() {
       assertEquals(
               5.0,
               service.getPrice("Umbrella near water")
       );
       assertEquals(
               2.0,
               service.getPrice("Beach chair")
       );
       assertEquals(
               7.0,
               service.getPrice("Umbrella + two chairs")
       );
       assertEquals(
               -1.0,
               service.getPrice("Unknown Facility")
       );
   }
   
//Tests that a reservation is created successfully.    
   @Test
   public void testCreateReservation() {
       Reservation res = service.createReservation(
               "Zainab",
               "Bilaj Al Jazayer",
               "2026-12-01",
               "Beach chair"
       );
       assertNotNull(res);
       assertEquals("Zainab", res.getVisitorName());
       assertEquals(2.0, res.getPrice());
       assertFalse(res.isConfirmed());
   }
   
//Tests that a reservation is confirmed successfully when payment succeeds. 
   @Test
   public void testConfirmReservationSuccess() {
       Reservation res = service.createReservation(
               "Zainab",
               "Bilaj Al Jazayer",
               "2026-12-01",
               "Beach chair"
       );
       boolean confirmed = service.confirmReservation(res, true);
       assertTrue(confirmed);
       assertTrue(res.isConfirmed());
       assertEquals(
               4,
               repository.getAvailableCount(
                       "Bilaj Al Jazayer",
                       "Beach chair"
               )
       );
   }
   
    // test reservation confirmation when the payment fails
   @Test
   public void testConfirmReservationFailedPayment() {
       Reservation res = service.createReservation(
               "Zainab",
               "Bilaj Al Jazayer",
               "2026-12-01",
               "Beach chair"
       );
       boolean confirmed = service.confirmReservation(res, false);
       assertFalse(confirmed);
       assertFalse(res.isConfirmed());
       assertEquals(
               5,
               repository.getAvailableCount(
                       "Bilaj Al Jazayer",
                       "Beach chair"
               )
       );
   }
}