import java.util.*;

public class Dish {
    private final String name;
    private final int time;

    Dish(Map.Entry<String, Integer> dish) {
        this.name = dish.getKey();
        this.time = dish.getValue();
    }

    public String getName() {
        return name;
    }

    public int getTime() {
        return time;
    }
}
