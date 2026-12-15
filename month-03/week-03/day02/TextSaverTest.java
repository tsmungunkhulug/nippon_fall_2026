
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
 * The test class TextSaverTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class TextSaverTest
{
   @TempDir
   Path tempDir; 
    
   @Test
   public void textSaver() throws IOException { 
       TextSaver saver = new TextSaver();
       Path file = tempDir.resolve("note.txt");
       assertTrue(saver.saveText(file.toString(), "sain baina uu"));
       assertFalse(saver.saveText(null, "test"));
   }
}
