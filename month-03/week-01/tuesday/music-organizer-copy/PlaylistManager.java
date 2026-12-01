import java.util.ArrayList;
/**
 * Write a description of class h here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PlaylistManager {
    private ArrayList<Song> tracks;
    
    public PlaylistManager() {
        tracks = new ArrayList();
    }
    
    public void addTrack(Song s) {
        if(s != null){
            tracks.add(s);
        }
    }
    
    public ArrayList<Song> getSongsByArtist(String artist) {
        ArrayList<Song> result = new ArrayList<>();
        for(Song s : tracks){
            if(s.getArtist().equals(artist)){
                result.add(s);
            }
        }
        return result;
    }
    public int removeShortSongs(int minSeconds) {
        int removedCount = 0;
        for(int i = tracks.size() - 1; i >= 0; i--){
            if(tracks.get(i).getSeconds() < minSeconds){
                tracks.remove(i);
                removedCount++;
            }
        }
        return removedCount;
    }
}