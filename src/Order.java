/**
 * Класс Order представляет заказ посетителя ресторана
 * Хранит номер заказа, название блюда и время его создания
 *
 * Каждый заказ создается официантом и передается на кухню
 *
 * @author Анна Капина
 */
public class Order {

    /**
     * Уникальный номер заказа
     */
    private final int id;

    /**
     * Название заказанного блюда
     */
    private final String dishName;

    /**
     * Время создания заказа в миллисекундах
     */
    private final long createdTime;

    /**
     * Создает новый заказ
     *
     * @param id уникальный номер заказа
     * @param dishName название заказанного блюда
     */
    public Order(int id, String dishName) {
        this.id = id;
        this.dishName = dishName;
        this.createdTime = System.currentTimeMillis();
    }

    /**
     * Возвращает номер заказа
     *
     * @return номер заказа
     */
    public int getId() {
        return id;
    }

    /**
     * Возвращает название блюда
     *
     * @return название блюда
     */
    public String getDishName() {
        return dishName;
    }

    /**
     * Возвращает время создания заказа
     *
     * @return время создания в миллисекундах
     */
    public long getCreatedTime() {
        return createdTime;
    }

    /**
     * Возвращает текстовое представление заказа
     *
     * @return строка с номером заказа и названием блюда
     */
    @Override
    public String toString() {
        return "Заказ №" + id + ": " + dishName;
    }
}
