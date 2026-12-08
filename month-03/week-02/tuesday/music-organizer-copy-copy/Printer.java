
/**
 * Write a description of class Printer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Printer
{
    
    
    public String print(String text){
        return text;
    }
    
    public String print(int x){
        return "<" + x + ">";
    }
    
    public String print(String x,int y){
        String word = "";
        for(int i = 0; i < y; i++){
            word = word + x;
        }
        return word;
    }
}
