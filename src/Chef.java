import java.util.concurrent.ThreadLocalRandom;

/**
 * Класс Chef представляет повара ресторана
 *
 * Каждый повар работает в отдельном потоке, получает заказы и готовит их
 * 
 * @author Татьяна Сосновских
 */
public class Chef implements Runnable {

    /** Имя повара */
    private final String name;

    /** Общая кухня */
    private final Kitchen kitchen;

    /** Статистика ресторана */
    private final Statistics statistics;

    /**
     * Создает нового повара
     *
     * @param name имя повара
     * @param kitchen кухня
     * @param statistics статистика
     */
    public Chef(String name, Kitchen kitchen, Statistics statistics) {
        this.name = name;
        this.kitchen = kitchen;
        this.statistics = statistics;
    }

    /**
     * Основной цикл работы повара
     */
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Order order = kitchen.getOrders().take();
                kitchen.getEquipment().acquire();
                try {
                    System.out.println(name + " начал готовить заказ №" + order.getId());
                    Thread.sleep(ThreadLocalRandom.current() .nextInt(2000, 5001));
                    System.out.println(name + " приготовил заказ №" + order.getId());

                    statistics.orderPrepared();
                } 
                finally {
                    kitchen.getEquipment().release();
                }
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}