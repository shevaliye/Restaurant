import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();
        try {
            TimeUnit.SECONDS.sleep(15); // Работаем 15 секунд

            System.out.println("\n=== Ресторан закрывается ===");
            restaurant.shutdown();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            restaurant.shutdown();
        }
    }
}