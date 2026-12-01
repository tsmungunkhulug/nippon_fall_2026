

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class CinemaRowTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class CinemaRowTest
{
    @Test
     public void testBookingAndFreeCount() {
     CinemaRow row = new CinemaRow(5);
     assertEquals(5, row.countFreeSeats());
     assertTrue(row.bookSeat(2));
     assertFalse(row.bookSeat(2)); // Давхар захиалах боломжгүй
     assertEquals(4, row.countFreeSeats());
     }
    @Test
    public void testAdjacentFreeSeats() {
         CinemaRow row = new CinemaRow(4);
         row.bookSeat(0);
         assertTrue(row.hasTwoAdjacentFreeSeats());
         row.bookSeat(2);
         assertFalse(row.hasTwoAdjacentFreeSeats());
    }
    @Test
    public void testInvalidSeatIndex() {
         CinemaRow row = new CinemaRow(4);
         assertFalse(row.bookSeat(-1));
         assertFalse(row.bookSeat(5));
    }
}
