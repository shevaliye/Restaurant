import java.util.concurrent.BlockingQueue;

public class Waiter extends Thread {
    private final BlockingQueue<Dish> kitchenQueue;
    private final BlockingQueue<Dish> orderQueue;
    private final BlockingQueue<Dish> readyQueue;
    private final String name;
    private volatile boolean running = true;

    Waiter(BlockingQueue<Dish> kitchenQueue, BlockingQueue<Dish> orderQueue, BlockingQueue<Dish> readyQueue, String name) {
        this.kitchenQueue = kitchenQueue;
        this.orderQueue = orderQueue;
        this.readyQueue = readyQueue;
        this.name = name;
    }

    @Override
    public void run() {
        while (running && !Thread.currentThread().isInterrupted()) {
            try {
                Dish order1 = orderQueue.take();
                System.out.println(name + " принял заказ: " + order1.getName());
                Thread.sleep(500);

                kitchenQueue.put(order1);
                System.out.println(name + " передал заказ на кухню: " + order1.getName());

                Dish order2 = readyQueue.take();
                System.out.println(name + " забирает готовое блюдо: " + order2.getName());
                Thread.sleep(500);
                System.out.println(name + " доставил блюдо клиенту: " + order2.getName());

            } catch (Exception e) {
                System.out.println(name + " прерван");
            }
        }
    }

    public void stopWork() {
        running = false;
    }
}
