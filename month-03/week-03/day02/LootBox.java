import java.util.Random;

public class LootBox {
    private Random rand;
    private int legendaryCount;
    private int totalOpens;

    public LootBox() {
        // TODO 1: rand болон тоолууруудыг эхлүүлнэ үү
        rand = new Random();
        legendaryCount = 0;
        totalOpens = 0;
    }

    public String openBox() {
        // TODO 2: totalOpens-ийг нэмэгдүүлж, rand.nextDouble() ашиглан
        // 60% "Энгийн сэлэм", 30% "Ховор бамбай", 10% "Домогт титэм" буцаана уу
        totalOpens = totalOpens + 1;
        double  chance = rand.nextDouble();
        if(chance < 0.6){
            return "Normal Sword";
        }
        else if(chance < 0.9){
            return "Rare Shield";
        }
        else {
            legendaryCount = legendaryCount + 1;
            return "Legendary Crown";
        }
    }

    public int getLegendaryCount() {
        return legendaryCount;
    }

    public int getTotalOpens() {
        return totalOpens;
    }
}