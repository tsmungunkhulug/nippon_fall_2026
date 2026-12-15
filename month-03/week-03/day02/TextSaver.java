import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
/**
 * Write a description of class TextSaver here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TextSaver
{
    public boolean saveText(String filePath, String content){
       if(filePath == null || content == null){
           return false;
       }
       
       try (PrintWriter out = new PrintWriter(new FileWriter(filePath))){
           out.println(content);
           return true;
       }
       catch (IOException io){
           return false;
       }
    }
}
