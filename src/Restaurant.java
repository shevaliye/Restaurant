import java.util.*;

public class Restaurant {
    private final Kitchen kitchen;

    public Restaurant() {
        System.out.println("=== Рестран открылся ===");

        kitchen = new Kitchen();
        kitchen.cookers();
    }

    public void shutdown() {
        if (kitchen != null) {
            kitchen.stopCoooking();
        }
        System.out.println("=== Ресторан закрыт! ===");
    }
}
