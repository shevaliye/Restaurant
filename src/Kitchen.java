import java.util.*;
import java.util.concurrent.*;

public class Kitchen {
    private final ExecutorService executor;
    private final BlockingQueue<Dish> kitchenQueue;
    private final BlockingQueue<Dish> orderQueue;
    private final BlockingQueue<Dish> readyQueue;
    private final ArrayList<Waiter> waiters;
    private final ArrayList<Map.Entry<String, Integer>> menu;
    private Thread threadClients;
    private volatile boolean running = true;

    Kitchen() {
        executor = Executors.newFixedThreadPool(2);
        kitchenQueue = new ArrayBlockingQueue<>(10);
        waiters = new ArrayList<>();
        readyQueue = new ArrayBlockingQueue<>(10);
        orderQueue = new LinkedBlockingQueue<>();
        menu = new ArrayList<>();
        initializeMenu();
        initializeClients();
        initializeWaiters();
    }

    private void initializeMenu() {
        menu.add(Map.entry("Мясо", 1500));
        menu.add(Map.entry("Картошка", 1000));
        menu.add(Map.entry("Пельмени", 800));
        menu.add(Map.entry("Суп", 1200));
        menu.add(Map.entry("Салат", 700));
        menu.add(Map.entry("Компот", 200));
    }

    private void initializeClients() {
        Client clients = new Client(menu, orderQueue);
        threadClients = new Thread(clients);
        threadClients.start();
    }

    private void initializeWaiters() {
        for (int i = 1; i < 4; i++) {
            String waiterName = "Официант-" + i;
            Waiter waiter = new Waiter(kitchenQueue, orderQueue, readyQueue, waiterName);
            waiters.add(waiter);
            waiter.start();
        }
    }

    public void cookers() {
        for (int i = 1; i < 3; i++) {
            String cookerName = "Повар-" + i;
            executor.submit(() -> run(cookerName));
        }
    }

    public void run(String cookerName) {
        while (running && !Thread.currentThread().isInterrupted()) {
            try {
                Dish dish = kitchenQueue.take();

                System.out.println(cookerName + " начал готовить: " + dish.getName());

                Thread.sleep(dish.getTime());

                System.out.println(cookerName + " приготовил: " + dish.getName());

                readyQueue.put(dish);
                System.out.println(cookerName + " отправил готовое блюдо: " + dish.getName());

            } catch (Exception e) {
                System.out.println(cookerName + " прерван");
            }
        }
    }

    public void stopCoooking() {
        System.out.println("Завершение работы кухни...");
        running = false;

        if (threadClients != null && threadClients.isAlive()) {
            threadClients.interrupt();
        }

        for (Waiter waiter : waiters) {
            waiter.stopWork();
            waiter.interrupt();
        }
        executor.shutdownNow();
        try {
            // Ждем завершения
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                System.out.println("Повара не завершились вовремя");
            }

            if (threadClients != null) {
                threadClients.join(3000);
            }

            for (Waiter waiter : waiters) {
                waiter.join(2000);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Кухня завершила работу");
    }
}