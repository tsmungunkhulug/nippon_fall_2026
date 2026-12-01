

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class WaitingLineTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class WaitingLineTest
{
    @Test
    public void TestEverything(){
        WaitingLine queue = new WaitingLine(2);
        queue.join("bat");
        queue.join("bold");
        queue.join("suh");
        assertEquals(2, queue.getWaitingCount());
        assertEquals("bat", queue.serveNext());
    }
}
