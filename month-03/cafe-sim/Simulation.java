
import java.util.Random;

/**
 * Simulation — цайны газрыг минут минутаар алхуулна.
 * Минут бүр: arrivalChance хувийн магадлалтай шинэ хүн ирнэ,
 * лангуу нэг минут ажиллана.
 */
public class Simulation {
    private Cafe cafe;
    private Random random;
    private int arrivalChance;
    private int minute;
    private int arrived;
    private int served;
    private int longestLine;
    private Customer current;
    private int minutesLeft;

    public Simulation(long seed, int arrivalChance) {
        cafe = new Cafe();
        random = new Random(seed);
        this.arrivalChance = arrivalChance;
    }

    public Cafe getCafe() {
        return cafe;
    }

    public int getMinute() {
        return minute;
    }

    public int getArrived() {
        return arrived;
    }

    public int getServed() {
        return served;
    }

    public int getLongestLine() {
        return longestLine;
    }

    /**
     * Санамсаргүй төрлийн үйлчлүүлэгч үүсгэнэ.
     */
    public Customer randomCustomer(String name) {
        int type = random.nextInt(4);

        if (type == 0) {
            return new Customer(name);
        } else if (type == 1) {
            return new TeaCustomer(name);
        } else if (type == 2) {
            return new CoffeeCustomer(name);
        } else {
            return new LunchCustomer(name);
        }
    }

    /**
     * Лангуу нэг минут ажиллана.
     */
    public void serveOneMinute() {
        if (current == null) {
            current = cafe.serveNext();

            if (current != null) {
                minutesLeft = current.getServiceMinutes();
            }
        }

        if (current != null) {
            minutesLeft = minutesLeft - 1;

            if (minutesLeft <= 0) {
                served = served + 1;
                current = null;
            }
        }
    }

    /**
     * Нэг минутын симуляци.
     */
    public void step() {
        if (random.nextInt(100) < arrivalChance) {
            String name = "Customer " + (arrived + 1);

            Customer customer = randomCustomer(name);

            cafe.join(customer);
            arrived = arrived + 1;
        }

        if (cafe.getLineLength() > longestLine) {
            longestLine = cafe.getLineLength();
        }

        serveOneMinute();

        minute = minute + 1;
    }

    /**
     * Симуляцийг minutes удаа ажиллуулна.
     */
    public void run(int minutes) {
        for (int i = 0; i < minutes; i++) {
            step();
        }
    }
}

