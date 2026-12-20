import java.util.List;

/**
 * Класс Chef моделирует работу повара ресторана (Consumer).
 * Повар получает заказы из общей очереди, ограничивает доступ к оборудованию
 * с помощью Semaphore и готовит блюда в отдельном потоке.
 *
 * @author Татьяна Сосновских
 * @author Екатерина Ершова
 */
public class Chef implements Runnable {

    private final String name;
    private final Kitchen kitchen;
    private final Statistics statistics;


    /**
     * Создаёт экземпляр повара.
     *
     * @param name       имя повара для отображения в логах и статистике
     * @param kitchen    кухня, откуда берутся заказы и запрашивается оборудование
     * @param statistics объект для учёта статистики приготовления
     */
    public Chef(String name, Kitchen kitchen, Statistics statistics) {
        this.name = name;
        this.kitchen = kitchen;
        this.statistics = statistics;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Order order = kitchen.getOrders().take();

                if (order.isPoisonPill()) {
                    Restaurant.log(name + " закончил работу.");
                    break;
                }

                long waitingTime = Math.max(0L, System.currentTimeMillis() - order.getCreatedTime());
                long cookingTime = calculateCookingTime(order.getDishes());

                kitchen.getEquipment().acquire();
                long cookingStarted = System.currentTimeMillis();
                try {
                    Restaurant.log(name + " начал готовить " + order
                            + " (ожидание: " + waitingTime + " мс, норма: " + cookingTime + " мс).");
                    Thread.sleep(cookingTime);
                    long actualCookingTime = Math.max(0L, System.currentTimeMillis() - cookingStarted);
                    statistics.recordPrepared(name, waitingTime, actualCookingTime);
                    Restaurant.log(name + " приготовил " + order + ".");
                } finally {
                    kitchen.getEquipment().release();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Restaurant.log(name + " был прерван.");
        }
    }

    /**
     * Вычисляет суммарное время приготовления заказа по его составу.
     *
     * @param dishes список блюд в заказе
     * @return время приготовления в миллисекундах
     */
    private long calculateCookingTime(List<String> dishes) {
        long total = 0L;
        for (String dish : dishes) {
            switch (dish) {
                case "Пицца":
                    total += 1200L;
                    break;
                case "Паста":
                    total += 900L;
                    break;
                case "Салат":
                    total += 500L;
                    break;
                case "Суп":
                    total += 700L;
                    break;
                case "Стейк":
                    total += 1500L;
                    break;
                case "Чай":
                    total += 300L;
                    break;
                case "Американо":
                    total += 400L;
                    break;
                default:
                    total += 600L;
                    break;
            }
        }
        return Math.max(300L, total);
    }
}
