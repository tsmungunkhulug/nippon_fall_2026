
/**
 * Write a description of class Song here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Song {
     private String title;
     private String artist;
     private int seconds;
     public Song(String title, String artist, int seconds) {
         this.title = title;
         this.artist = artist;
         this.seconds = seconds;
     }
    
     public String getArtist() {
         return artist;
     }
     public int getSeconds() {
         return seconds;
     }
}