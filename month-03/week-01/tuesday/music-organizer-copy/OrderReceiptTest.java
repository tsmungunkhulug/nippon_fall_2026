

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class OrderReceiptTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class OrderReceiptTest
{
    @Test
    public void testAddItem() {
        OrderReceipt receipt = new OrderReceipt();
        OrderItem apple = new OrderItem("Apple", "Jims", 5000);
        receipt.addItem(apple);
        assertEquals(5000.0, receipt.getCategoryTotal("Jims"));
    }

    @Test
    public void testCategoryTotal() {
        OrderReceipt receipt = new OrderReceipt();
        receipt.addItem(new OrderItem("Apple", "Jims", 5000));
        receipt.addItem(new OrderItem("Banana", "Jims", 4000));
        receipt.addItem(new OrderItem("Milk", "Huns", 6000));
        receipt.addItem(new OrderItem("Orange", "Jims", 3000));
        assertEquals(12000.0, receipt.getCategoryTotal("Jims"));
        assertEquals(6000.0, receipt.getCategoryTotal("Huns"));
    }
    
    @Test
    public void testCategoryNotFound() {
        OrderReceipt receipt = new OrderReceipt();
        receipt.addItem(new OrderItem("Apple", "Jims", 5000));
        assertEquals(0.0, receipt.getCategoryTotal("Undaa"));
    }

    @Test
    public void testStringEquals() {
        OrderReceipt receipt = new OrderReceipt();
        String category1 = new String("Jims");
        String category2 = new String("Jims");
        receipt.addItem(new OrderItem("Apple", category1, 5000));
        assertEquals(5000.0, receipt.getCategoryTotal(category2));
    }
}

