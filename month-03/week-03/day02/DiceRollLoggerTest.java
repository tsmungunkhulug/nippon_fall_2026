
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Paths;

/**
 * The test class DiceRollLoggerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class DiceRollLoggerTest
{
    @TempDir
    Path tempDir; 
   
    @Test
    public void testDiceRollLoggerCreatesVisibleCsv() throws IOException {
        DiceRollLogger logger = new DiceRollLogger();
        String fileName = "dice_log.csv";

        assertTrue(logger.logRolls(fileName, 10));

        List<String> lines = Files.readAllLines(Paths.get(fileName));
        assertEquals(11, lines.size());
        assertEquals("RollNumber,FaceValue", lines.get(0));

        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            assertEquals(2, parts.length);
            int face = Integer.parseInt(parts[1]);
            assertTrue(face >= 1 && face <= 6);
        }
    }
}
