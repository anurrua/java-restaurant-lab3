import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Класс Waiter моделирует работу официанта ресторана (Producer).
 *
 * Каждый официант работает в отдельном потоке, создаёт заказы со случайным
 * составом блюд через случайные интервалы времени и помещает их в общую очередь.
 *
 * @author Анна Капина
 */
public class Waiter implements Runnable {

    /** Счётчик для создания уникальных номеров заказов. */
    private static final AtomicInteger ORDER_COUNTER = new AtomicInteger(1);

    /** Меню ресторана. */
    private static final String[] MENU = {
            "Пицца",
            "Паста",
            "Салат",
            "Суп",
            "Стейк",
            "Чай",
            "Американо"
    };

    private final int waiterId;
    private final BlockingQueue<Order> orders;
    private final Statistics statistics;
    private final long workTimeMillis;

    /**
     * Создаёт экземпляр официанта.
     *
     * @param waiterId       уникальный идентификатор официанта
     * @param orders         общая очередь заказов кухни
     * @param statistics     объект для регистрации принятых заказов
     * @param workTimeMillis длительность приёма заказов в миллисекундах
     */
    public Waiter(int waiterId, BlockingQueue<Order> orders, Statistics statistics, long workTimeMillis) {
        this.waiterId = waiterId;
        this.orders = orders;
        this.statistics = statistics;
        this.workTimeMillis = workTimeMillis;
    }

    @Override
    public void run() {
        long deadline = System.currentTimeMillis() + workTimeMillis;
        try {
            while (System.currentTimeMillis() < deadline) {
                long remaining = deadline - System.currentTimeMillis();
                if (remaining <= 0) {
                    break;
                }
                int delay = ThreadLocalRandom.current().nextInt(300, 1501);
                Thread.sleep(Math.min(delay, (int) Math.min(remaining, Integer.MAX_VALUE)));

                if (System.currentTimeMillis() >= deadline) {
                    break;
                }

                List<String> dishes = generateRandomDishes();
                int orderId = ORDER_COUNTER.getAndIncrement();
                Order order = new Order(orderId, dishes);

                orders.put(order);
                statistics.recordCreated();
                Restaurant.log("Официант " + waiterId + " принял " + order);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            Restaurant.log("Официант " + waiterId + " завершил приём заказов.");
        }
    }

    private List<String> generateRandomDishes() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int dishCount = random.nextInt(1, 4); // от 1 до 3 блюд в заказе
        List<String> selected = new ArrayList<>(dishCount);
        for (int i = 0; i < dishCount; i++) {
            selected.add(MENU[random.nextInt(MENU.length)]);
        }
        return selected;
    }
}
