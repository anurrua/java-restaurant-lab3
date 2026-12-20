import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Управляет жизненным циклом ресторана: запускает потоки официантов и поваров,
 * координирует завершение приёма заказов, дожидается выполнения всех принятых
 * заказов и корректно останавливает пул потоков.
 *
 * @author Екатерина Ершова
 */
public class Restaurant {

    private static final Object LOG_LOCK = new Object();

    private final Kitchen kitchen;
    private final Statistics statistics;

    private ExecutorService waiterPool;
    private ExecutorService chefPool;
    private List<Future<?>> waiterFutures = new ArrayList<>();
    private int chefCount;
    private long startTimeMillis;

    /**
     * Создаёт объект ресторана с заданной кухней и модулем статистики.
     *
     * @param kitchen    кухня с очередью заказов и оборудованием
     * @param statistics объект сбора статистики симуляции
     */
    public Restaurant(Kitchen kitchen, Statistics statistics) {
        this.kitchen = kitchen;
        this.statistics = statistics;
    }

    /**
     * Потокобезопасно выводит сообщение о событии в консоль.
     *
     * @param message текст сообщения для логирования
     */
    public static void log(String message) {
        synchronized (LOG_LOCK) {
            System.out.println(message);
        }
    }

    /**
     * Запускает потоки официантов и поваров.
     *
     * @param waiters количество официантов
     * @param chefs количество поваров
     * @param workTimeMillis длительность приёма заказов в миллисекундах
     */
    public void startRestaurant(int waiters, int chefs, long workTimeMillis) {
        this.chefCount = chefs;
        this.startTimeMillis = System.currentTimeMillis();
        this.waiterFutures = new ArrayList<>(waiters);

        this.waiterPool = Executors.newFixedThreadPool(waiters);
        this.chefPool = Executors.newFixedThreadPool(chefs);

        for (int i = 1; i <= chefs; i++) {
            chefPool.submit(new Chef("Повар-" + i, kitchen, statistics));
        }

        for (int i = 1; i <= waiters; i++) {
            Future<?> future = waiterPool.submit(
                    new Waiter(i, kitchen.getOrders(), statistics, workTimeMillis)
            );
            waiterFutures.add(future);
        }
    }

    /**
     * Штатно закрывает ресторан:
     * 1. Ожидает завершения всех официантов.
     * 2. Отправляет по одному сигналу остановки (poison pill) каждому повару.
     * 3. Дожидается выполнения всех ранее принятых заказов и завершения поваров.
     */
    public void closeRestaurant() {
        if (waiterPool != null) {
            waiterPool.shutdown();
            for (Future<?> future : waiterFutures) {
                try {
                    future.get();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    log("Ошибка при завершении официанта: " + e.getMessage());
                }
            }
            try {
                if (!waiterPool.awaitTermination(15, TimeUnit.SECONDS)) {
                    waiterPool.shutdownNow();
                }
            } catch (InterruptedException e) {
                waiterPool.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        log("Приём заказов завершён. Дожидаемся выполнения оставшихся заказов...");

        if (chefPool != null) {
            for (int i = 0; i < chefCount; i++) {
                try {
                    kitchen.getOrders().put(Order.poisonPill());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    chefPool.shutdownNow();
                    break;
                }
            }

            chefPool.shutdown();
            try {
                if (!chefPool.awaitTermination(5, TimeUnit.MINUTES)) {
                    chefPool.shutdownNow();
                }
            } catch (InterruptedException e) {
                chefPool.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        long totalDuration = System.currentTimeMillis() - startTimeMillis;
        statistics.setSimulationDurationMillis(totalDuration);
    }
}
