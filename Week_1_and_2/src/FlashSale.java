import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FlashSale {
    private static AtomicInteger stock = new AtomicInteger(100);
    private static Queue<Integer> waitingList = new LinkedList<>();

    public static void purchase(int userId) {
        // Atomic check and decrement
        if (stock.get() > 0) {
            int currentStock = stock.decrementAndGet();
            if (currentStock >= 0) {
                System.out.println("User " + userId + " purchased. Stock left: " + currentStock);
                return;
            }
        }
        waitingList.add(userId);
        System.out.println("User " + userId + " added to waiting list at position " + waitingList.size());
    }

    public static void main(String[] args) {
        // Simulating 105 users for 100 items
        for (int i = 1; i <= 105; i++) {
            purchase(i);
        }
    }
}
