import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PlaylistManagerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PlaylistManagerTest
{
    @Test
    public void testGetSongsByArtist() {
         PlaylistManager pm = new PlaylistManager();
         pm.addTrack(new Song("Улаанбаатарын үдэш", "Баяр", 210));
         pm.addTrack(new Song("Хайрын дуу", "Ану", 180));
         pm.addTrack(new Song("Салхи", "Баяр", 240));
         ArrayList<Song> bayarSongs = pm.getSongsByArtist(new
         String("Баяр"));
         assertEquals(2, bayarSongs.size());
    }
    @Test
    public void testRemoveShortSongs() {
        PlaylistManager pm = new PlaylistManager();
        pm.addTrack(new Song("Улаанбаатарын үдэш", "Баяр", 45));
        pm.addTrack(new Song("Хайрын дуу", "Ану", 30));
        pm.addTrack(new Song("Салхи", "Баяр", 180));
        assertEquals(2, pm.removeShortSongs(60));
    }
}
