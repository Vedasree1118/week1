
    import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

    class InventoryManager {

        private ConcurrentHashMap<String, AtomicInteger> stock = new ConcurrentHashMap<>();
        private Map<String, Queue<Integer>> waitingList = new ConcurrentHashMap<>();

        public void addProduct(String productId, int count) {
            stock.put(productId, new AtomicInteger(count));
            waitingList.put(productId, new LinkedList<>());
        }

        public int checkStock(String productId) {
            return stock.get(productId).get();
        }

        public synchronized String purchaseItem(String productId, int userId) {

            AtomicInteger current = stock.get(productId);

            if (current.get() > 0) {
                int remaining = current.decrementAndGet();
                return "Success, remaining: " + remaining;
            } else {
                waitingList.get(productId).offer(userId);
                return "Added to waiting list. Position: " +
                        waitingList.get(productId).size();
            }
        }
    }
