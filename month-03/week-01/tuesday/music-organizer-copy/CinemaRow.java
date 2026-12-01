
/**
 * Write a description of class CinemaRow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CinemaRow
{
    private boolean[] seats;
    
    public CinemaRow(int totalSeats){
        if(totalSeats > 0){
            seats = new boolean[totalSeats];
        }
        if(totalSeats <= 0){
            seats = new boolean[10];
        }
    }
    
    public boolean bookSeat(int seatIndex){
        if(seatIndex >= 0 && seatIndex < seats.length && !seats[seatIndex]){
            seats[seatIndex] = true;
            return true;
        }
        return false;
    }
    
    public int countFreeSeats(){
        int count = 0;
        for(int i = 0; i < seats.length; i++){
            if(!seats[i]){
                count++;
            }
        }
        return count;
    }
    
    public boolean hasTwoAdjacentFreeSeats(){
        for(int i = 0; i < seats.length - 1; i++){
            if(!seats[i] && !seats[i + 1]){
                return true;
            }
        }
        return false;
    }
}
