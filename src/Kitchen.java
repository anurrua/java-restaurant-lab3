import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

/**
 * Класс Kitchen представляет кухню ресторана.
 * Хранит общую ограниченную очередь заказов и семафор,
 * ограничивающий одновременное использование оборудования.
 *
 * @author Татьяна Сосновских
 */
public class Kitchen {

    /** Общая очередь заказов с ограниченной вместимостью. */
    private final BlockingQueue<Order> orders;

    /** Семафор кухонного оборудования (честный режим предотвращает голодание потоков). */
    private final Semaphore equipment;

    /**
     * Создаёт кухню с вместимостью очереди по умолчанию (10 заказов).
     *
     * @param equipmentCount количество единиц оборудования
     */
    public Kitchen(int equipmentCount) {
        this(equipmentCount, 10);
    }

    /**
     * Создаёт кухню с заданным количеством оборудования и вместимостью очереди.
     *
     * @param equipmentCount количество единиц оборудования
     * @param queueCapacity максимальное количество ожидающих заказов
     */
    public Kitchen(int equipmentCount, int queueCapacity) {
        if (equipmentCount <= 0 || queueCapacity <= 0) {
            throw new IllegalArgumentException(
                    "Количество оборудования и вместимость очереди должны быть положительными.");
        }
        this.orders = new LinkedBlockingQueue<>(queueCapacity);
        this.equipment = new Semaphore(equipmentCount, true);
    }

    /**
     * Возвращает общую ограниченную очередь заказов.
     *
     * @return блокирующая очередь заказов
     */
    public BlockingQueue<Order> getOrders() {
        return orders;
    }

    /**
     * Возвращает семафор для управления доступом к кухонному оборудованию.
     *
     * @return семафор оборудования
     */
    public Semaphore getEquipment() {
        return equipment;
    }
}
