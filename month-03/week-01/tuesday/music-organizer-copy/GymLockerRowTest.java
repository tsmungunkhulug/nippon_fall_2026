

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GymLockerRowTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GymLockerRowTest
{
    @Test
    public void testEverything(){
        GymLockerRow locker = new GymLockerRow(5);
        locker.assignLocker(3, "bold");
        assertFalse(locker.assignLocker(3, "bat"));
        assertEquals(1, locker.countOccupied());
    }
}
