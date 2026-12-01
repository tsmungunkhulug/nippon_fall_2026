
/**
 * Write a description of class OrderItem here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrderItem
{
    private String name;
    private String category;
    private double price;
    
    public OrderItem(String name1, String category1, double price1){
        name = name1;
        category = category1;
        price = price1;
    }
    
    public String getCategory(){
        return category;
    }
    
    public double getPrice(){
        return price;
    }
}
