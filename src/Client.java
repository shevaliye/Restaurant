import java.util.ArrayList;
import java.util.Random;
import java.util.*;
import java.util.concurrent.BlockingQueue;

public class Client implements Runnable {
    private final ArrayList<Map.Entry<String, Integer>> menu;
    private final BlockingQueue<Dish> orderQueue;

    Client(ArrayList<Map.Entry<String, Integer>> menu, BlockingQueue<Dish> orderQueue) {
        this.menu = menu;
        this.orderQueue = orderQueue;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Random random = new Random();
                int randomInt = random.nextInt(menu.size());
                Dish dish = new Dish(menu.get(randomInt));

                System.out.println("Клиент выбрал: " + dish.getName());

                orderQueue.put(dish);
                System.out.println("Клиент заказал: " + dish.getName());

                Thread.sleep(1000 + random.nextInt(2000));

            } catch (Exception e) {
                System.out.println("Клиент прерван");
                break;
            }
        }
    }

}
