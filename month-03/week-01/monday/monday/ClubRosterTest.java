

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class ClubRosterTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class ClubRosterTest
{
    @Test
    public void testAddMember(){
        ClubRoster member = new ClubRoster();
        member.addMember("nomin");
        member.addMember("bold");
        assertEquals(2, member.getMemberCount());
        member.removeMember("nomin");
        assertEquals(1, member.getMemberCount());
        assertFalse(member.removeMember("unknown"));
        assertEquals(1, member.getMemberCount());
    }
}
