

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class AnimalTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class AnimalTest
{
    @Test
    public void Test1(){
        Animal an = new Animal("cat");
        assertEquals("cat", an.getName());
        assertEquals("...", an.sound());
    }
    
    @Test
    public void Test2(){
        Dog banhar = new Dog("banhar");
        assertEquals("banhar", banhar.getName());
        assertEquals("woff woff", banhar.sound());
    }
    
    @Test
    public void Test3(){
        Cat tsashan = new Cat("tsashan");
        assertEquals("tsashan", tsashan.getName());
        assertEquals("meow meow", tsashan.sound());
    }
    
    @Test
    public void Test4(){
        Cow banner = new Cow("banner");
        assertEquals("banner", banner.getName());
        assertEquals("moo moo", banner.sound());
    }
}
