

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

/**
 * The test class SingleLineWriterTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class SingleLineWriterTest
{
    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @TempDir
    Path tempDir;
    
    @Test
    public void testSingleLineWriter() throws IOException
    {
        SingleLineWriter writer = new SingleLineWriter();
        Path file = tempDir.resolve("test.csv");
        assertTrue(writer.writeRow(file.toString(), "Anu,95"));
        List<String> lines = Files.readAllLines(file);
        assertEquals(1,lines.size());
        assertEquals("Anu,95", lines.get(0));
        assertFalse(writer.writeRow(null, "Test"));
    }
    
    @Test
    public void testSingleFile(){
        SingleLineWriter writer = new SingleLineWriter();
        assertTrue(writer.writeRow("output_test.csv", "Anu,95"));
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
        
    }
}
