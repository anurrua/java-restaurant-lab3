import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

/**
 * Класс Kitchen представляет кухню ресторана
 *
 * Хранит общую очередь заказов и ограниченное количество
 * кухонного оборудования, используемого поварами
 * 
 * @author Татьяна Сосновских
 */
public class Kitchen {

    /** Общая очередь заказов */
    private final BlockingQueue<Order> orders;

    /** Ограниченное количество кухонного оборудования */
    private final Semaphore equipment;

    /**
     * Создает кухню
     *
     * @param equipmentCount количество единиц оборудования
     */
    public Kitchen(int equipmentCount) {
        this.orders = new LinkedBlockingQueue<>();
        this.equipment = new Semaphore(equipmentCount);
    }

    /**
     * Возвращает очередь заказов
     *
     * @return очередь заказов
     */
    public BlockingQueue<Order> getOrders() {
        return orders;
    }

    /**
     * Возвращает семафор кухонного оборудования
     *
     * @return семафор оборудования
     */
    public Semaphore getEquipment() {
        return equipment;
    }
}