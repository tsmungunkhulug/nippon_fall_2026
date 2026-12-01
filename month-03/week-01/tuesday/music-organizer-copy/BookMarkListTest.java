

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class BookMarkListTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class BookMarkListTest
{
    @Test
    public void testAddAndRetrieveUrls(){
        BookMarkList list = new BookMarkList();
        list.addUrl("Bluej.org");
        list.addUrl("GitHub.com");
        assertEquals(2, list.getCount());
        assertEquals("GitHub.com", list.getUrl(1));
    }
}
