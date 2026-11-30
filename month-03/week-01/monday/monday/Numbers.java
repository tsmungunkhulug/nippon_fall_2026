import java.util.ArrayList; 
/**
 * Write a description of class numbers here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Numbers
{
    public ArrayList<Integer> numbers;
    
    public Numbers(){
        int[] integerNumbers = {1,2,3,4};
        double[] doubleNumbers = {2.5, 3.5, 4.5, 5.5};
        String[] stringNumbers = {"hello", "hi", "wsp"};
        char[] charNumbers = {'A','B', 'C'};
        numbers = new ArrayList();
    }
    
    public void addNumbers(int number){
        numbers.add(number);
    }
    
    public ArrayList<Integer> getList(){
        return numbers;
    }
    
    public int getMemberCount(){
        return numbers.size();
    }
    
    public void deleteMember(int index){
        numbers.remove(index);
    }
}
