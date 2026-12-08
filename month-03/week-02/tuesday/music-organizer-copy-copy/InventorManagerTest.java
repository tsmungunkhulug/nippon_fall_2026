

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class InventorManagerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class InventorManagerTest
{
    @Test
    public void testRestockAccumulatesQuantity(){
        InventorManager inv = new InventorManager();
        inv.restockItem("Dewter", 10);
        inv.restockItem("Dewter", 5);
        assertEquals(15, inv.checkStock("Dewter"));
        assertEquals(0, inv.checkStock("baohgui baraa"));
    }
    
    @Test
    public void testSellItemSuccess(){
        InventorManager inv = new InventorManager();
        inv.restockItem("uzeg",10);
        inv.sellItem("uzeg", 7);
        assertEquals(3, inv.checkStock("uzeg"));
    }
    
    @Test
    public void testSellItemFailsWhenInsufficentStock(){
        InventorManager inv = new InventorManager();
        inv.restockItem("bal", 5);
        inv.sellItem("bal", 8);
        assertFalse(inv.sellItem("bal", 8));
        assertEquals(5, inv.checkStock("bal"));
    }
}
