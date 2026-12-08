
/**
 * Write a description of class Cow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Cow extends Animal
{
    public Cow(String name){
        super(name);
    }
    
    @Override
    public String sound(){
        return "moo moo";
    }
}
