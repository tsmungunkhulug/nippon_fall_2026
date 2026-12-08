

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PersonTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PersonTest
{
    @Test
    public void test1(){
        Student student = new Student("bayr", "iCodeAcademy");
        assertEquals("hun: bayr"+ ", " + "iCodeAcademy", student.describe());
    }
    
    @Test 
    public void test2(){
        Person p = new Person("bold");
        assertEquals("hun: " + "bold", p.describe());
    }
    
    @Test
    public void test3(){
        Student student = new Student("bayr", "iCodeAcademy");
        assertEquals("bayr", student.getName());
    }
}
