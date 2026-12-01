 
/**
 * Write a description of class GymLockerRow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GymLockerRow
{
    private String[] owners;

    public GymLockerRow(int Count) {
        owners = new String[Count];
    }

    public boolean assignLocker(int index, String memberName) {
        if (index < 0 || index >= owners.length || memberName == null || owners[index] != null) {
            return false;
        }
        owners[index] = memberName;
        return true;
    }

    public int countOccupied() {
        int count = 0;
        for (int i = 0; i < owners.length; i++) {
            if (owners[i] != null) {
                count++;
            }
        }
        return count;
    }
}
