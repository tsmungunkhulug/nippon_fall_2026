import java.util.ArrayList;
import java.util.Random;

public class PinGenerator {
    private Random rand;
    private ArrayList<String> generatedPins;

    public PinGenerator() {
        rand = new Random();
        generatedPins = new ArrayList<String>();
        // TODO 1: rand болон generatedPins жагсаалтыг эхлүүлнэ үү
    }

    public String createPin(int length) {
        int digit = rand.nextInt(10);
        String pinCode = "";
        if(length <= 0){
            return "";
        }
        
        for(int i = 0; i < length; i++ ){
            pinCode = pinCode + digit;
        }
        
        generatedPins.add(pinCode);
        
        return pinCode;
        // TODO 2: length <= 0 бол "" буцаана.
        // Үгүй бол length удаа давтаж 0..9 санамсаргүй тоог текст рүү залгана.
        // Үүссэн кодыг generatedPins-д хадгалаад буцаана.
    }

    public boolean wasGenerated(String pin) {
        for(String generatedPin : generatedPins){
            if(generatedPin.equals(pin)){
                return true;
            }
        }
        
        return false;
        // TODO 3: generatedPins дотор pin байгаа эсэхийг .equals()-ээр шалгана уу
    }

    public int getTotalGenerated() {
        return generatedPins.size();
    }
}