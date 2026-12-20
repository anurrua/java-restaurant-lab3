import java.util.Collections;
import java.util.List;

/**
 * Класс Order представляет заказ посетителя ресторана.
 * Хранит уникальный номер заказа, состав (список блюд) и время создания.
 *
 * @author Анна Капина
 */
public class Order {

    /** Специальный сигнал остановки для штатного завершения работы поваров. */
    public static final int STOP_ORDER_ID = -1;

    /** Уникальный номер заказа (или STOP_ORDER_ID для сигнала остановки). */
    private final int id;

    /** Список блюд в заказе. */
    private final List<String> dishes;

    /** Время создания заказа в миллисекундах. */
    private final long createdTime;

    /**
     * Создаёт новый заказ с указанным составом блюд.
     *
     * @param id уникальный номер заказа
     * @param dishes список блюд в заказе
     */
    public Order(int id, List<String> dishes) {
        this.id = id;
        this.dishes = dishes == null ? Collections.emptyList() : List.copyOf(dishes);
        this.createdTime = System.currentTimeMillis();
    }

    /**
     * Создаёт служебный заказ-сигнал остановки.
     *
     * @return заказ с идентификатором STOP_ORDER_ID
     */
    public static Order poisonPill() {
        return new Order(STOP_ORDER_ID, Collections.emptyList());
    }

    /**
     * Проверяет, является ли заказ служебным сигналом остановки.
     *
     * @return {@code true}, если это сигнал остановки, иначе {@code false}
     */
    public boolean isPoisonPill() {
        return id == STOP_ORDER_ID;
    }

    /**
     * Возвращает уникальный идентификатор заказа.
     *
     * @return номер заказа
     */
    public int getId() {
        return id;
    }

    /**
     * Возвращает неизменяемый список блюд в заказе.
     *
     * @return список названий блюд
     */
    public List<String> getDishes() {
        return dishes;
    }

    /**
     * Возвращает время создания заказа.
     *
     * @return метка времени в миллисекундах
     */
    public long getCreatedTime() {
        return createdTime;
    }

    @Override
    public String toString() {
        if (isPoisonPill()) {
            return "STOP_ORDER";
        }
        return "Заказ №" + id + ": " + String.join(", ", dishes);
    }
}
