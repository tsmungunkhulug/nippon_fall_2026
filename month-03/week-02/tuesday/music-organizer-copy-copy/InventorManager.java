import java.util.HashMap;
/**
 * Write a description of class InventorManager here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class InventorManager
{
    private HashMap<String, Integer> stock;
    
    public InventorManager(){
        stock = new HashMap<>();
    }
    
    public void restockItem(String itemName, int quantity){
        if(itemName != null && quantity > 0){
            int s = stock.getOrDefault(itemName, 0);
            stock.put(itemName, s + quantity);            
        }
    }
    
    public boolean sellItem(String itemName, int quantity){
        int s = stock.getOrDefault(itemName, 0);
        if(quantity > 0 && s >= quantity){
            s = s - quantity;
            stock.put(itemName, s);
            return true;
        }
        return false;
    }
    
    public int checkStock(String itemName){
        int s = stock.getOrDefault(itemName, 0);
        return s;
    }
}
