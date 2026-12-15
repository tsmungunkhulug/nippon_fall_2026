import java.util.Random;

public class MultiDice {
    private Random rand;
    private int sides;

    public MultiDice(int sides) {
        // TODO 1: rand-ийг үүсгэж, sides >= 2 бол хадгална, үгүй бол 6 болгоно уу
        rand = new Random();
        if(sides >= 2){
            this.sides = sides;
        }
        this.sides = 6;
    }

    public int roll() {
        // TODO 2: 1-ээс sides хүртэлх санамсаргүй бүхэл тоо буцаана уу
        return rand.nextInt(sides) + 1;
    }

    public int rollSum(int times) {
        int s = 0;
        for(int i = 0; i < times; i++){
            s = s + roll();
        }
        return s;
        // TODO 3: Шоог times удаа хаяж нийлбэрийг буцаана уу
    }

    public int getSides() {
        return sides;
    }
}