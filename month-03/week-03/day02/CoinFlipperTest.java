import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CoinFlipperTest {

    @Test
    public void testInitialCountsAreZero() {
        CoinFlipper coin = new CoinFlipper();
        assertEquals(0, coin.getHeadsCount());
        assertEquals(0, coin.getTailsCount());
    }

    @Test
    public void testFlipUpdatesCountsAndReturnsValidText() {
        CoinFlipper coin = new CoinFlipper();
        for(int i = 0 ; i < 100; i++){
            String result = coin.flip();
            assertTrue(result.equals("heads") || result.equals("tails"));
        }
        
        assertEquals(100, coin.getHeadsCount() + coin.getTailsCount());

        // TODO 1: CoinFlipper объект үүсгэж, flip() методыг 100 удаа дуудна уу.
        // Буцаасан утга бүр "Сүлд" эсвэл "Тоо" мөн эсэхийг assertTrue()-ээр шалгаад,
        // эцэст нь getHeadsCount() + getTailsCount() == 100 байгааг баталгаажуулна уу.
    }

    @Test
    public void testResetClearsCounters() {
        CoinFlipper coin = new CoinFlipper();
        for(int i = 0 ; i < 10; i++){
            coin.flip();
        }
        
        coin.reset();
        
        assertEquals(0, coin.getHeadsCount());
        assertEquals(0, coin.getTailsCount());
        // TODO 2: Зоосыг хэд хэдэн удаа шидсэний дараа reset() дуудахад
        // getHeadsCount() болон getTailsCount() хоёулаа 0 болж тэглэгдэхийг шалгана уу.
    }
}