
/**
 * Write a description of class WaitingLine here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaitingLine
{
    private String[] queue;
    private int count;
    
    public WaitingLine(int maxCapacity){
        count = 0;
        queue = new String[maxCapacity];
    }
    
    public boolean join(String name){
        if(name != null && count < queue.length){
            queue[count] = name;
            count++;
            return true;
        }
        return false;
    }
    
    public String serveNext(){
        String s = queue[0];
        if(count == 0){
            return null;
        }
        for(int i = 0; i < queue.length - 1; i++){
            queue[i] = queue[i + 1];
        }
        
        queue[count - 1] = null;
        count--;
        if(s != null){
            return s;
        }
        return null;
    }
    
    public int getWaitingCount(){
        int waiting = 0;
        for(int i = 0; i < queue.length; i++){
            if(queue[i] != null){
                waiting++;
            }
        }
        return waiting;
    }
}
