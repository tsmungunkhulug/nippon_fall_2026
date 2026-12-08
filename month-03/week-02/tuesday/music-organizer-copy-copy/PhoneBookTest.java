

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PhoneBookTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PhoneBookTest
{
    @Test
    public void testSaveAndLookUpContacts(){
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Sarnai", "9911-0000");
        assertEquals("9911-0000", pb.lookUpNumber("Sarnai"));
        assertEquals(1, pb.getTotalContacts());
    }
    
    @Test
    public void testOverWriteExistingContact(){
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Sarnai", "9911-0000");
        pb.saveContact("Sarnai", "8811-2222");
        assertEquals("8811-2222", pb.lookUpNumber("Sarnai"));
        assertEquals(1, pb.getTotalContacts());
    }
    
    @Test
    public void testMissingContactReturnMessage(){
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Sarnai", "9911-0000");
        assertEquals("Contact Not Found", pb.lookUpNumber("bold"));
    }
}
