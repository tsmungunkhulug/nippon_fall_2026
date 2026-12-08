

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GradeRegistryTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GradeRegistryTest
{
    @Test
    public void test1(){
        GradeRegistry reg = new GradeRegistry();
        assertEquals(0.0, reg.calculateAverage());
    }
    
    @Test
    public void test2(){
        GradeRegistry reg = new GradeRegistry();
        reg.recordScore("SO1", 80);
        reg.recordScore("SO2", 90);
        reg.recordScore("SO3", 100);
        assertEquals(90.0, reg.calculateAverage());
    }
    
    @Test
    public void test3(){
        GradeRegistry reg = new GradeRegistry();
        reg.recordScore("SO1",70);
        reg.recordScore("SO1", 95);
        reg.recordScore("SO1", -10);
        reg.recordScore("SO1", 120);
        assertEquals(95.0, reg.calculateAverage());
    }
}
