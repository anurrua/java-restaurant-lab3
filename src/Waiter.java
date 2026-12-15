import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Класс Waiter моделирует работу официанта ресторана
 *
 * Каждый официант работает в отдельном потоке
 * Он создает заказы через случайные промежутки времени
 * и помещает их в общую очередь BlockingQueue
 *
 * @author Анна Капина
 */
public class Waiter implements Runnable {

    /**
     * Счетчик для создания уникальных номеров заказов
     */
    private static final AtomicInteger ORDER_COUNTER = new AtomicInteger(1);

    /**
     * Меню ресторана
     */
    private static final String[] MENU = {
            "Пицца",
            "Паста",
            "Салат",
            "Суп",
            "Стейк",
            "Чай",
            "Американо"
    };

    /**
     * Номер официанта
     */
    private final int waiterId;

    /**
     * Общая очередь заказов ресторана
     */
    private final BlockingQueue<Order> orders;

    /**
     * Продолжительность работы официанта в миллисекундах
     */
    private final long workTime;

    /**
     * Создает нового официанта
     *
     * @param waiterId номер официанта
     * @param orders общая очередь заказов
     * @param workTime продолжительность работы в миллисекундах
     */
    public Waiter(int waiterId, BlockingQueue<Order> orders, long workTime) {
        this.waiterId = waiterId;
        this.orders = orders;
        this.workTime = workTime;
    }

    /**
     * Запускает работу официанта в отдельном потоке
     *
     * Официант ожидает случайное время,
     * создает заказ и помещает его в очередь
     */
    @Override
    public void run() {
        long startTime = System.currentTimeMillis();
        try {
            while (System.currentTimeMillis() - startTime < workTime) {
                int delay = ThreadLocalRandom.current()
                        .nextInt(1000, 4001);
                Thread.sleep(delay);
                if (System.currentTimeMillis() - startTime >= workTime) {
                    break;
                }
                String dish = MENU[ ThreadLocalRandom.current() .nextInt(MENU.length) ];
                Order order = new Order( ORDER_COUNTER.getAndIncrement(), dish );
                orders.put(order);
                System.out.println( "Официант " + waiterId + " принял " + order );
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println( "Официант " + waiterId + " закончил работу." );
        }
    }
}
