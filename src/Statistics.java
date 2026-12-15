/**
 * Класс Statistics хранит статистику работы ресторана
 * 
 * @author Татьяна Сосновских
 */
public class Statistics {

    /** Количество приготовленных заказов */
    private int preparedOrders;

    /** Создает объект статистики */
    public Statistics() {
        preparedOrders = 0;
    }

    /** Увеличивает количество приготовленных заказов */
    public synchronized void orderPrepared() {
        preparedOrders++;
    }

    /**
     * Возвращает количество приготовленных заказов
     *
     * @return количество приготовленных заказов
     */
    public synchronized int getPreparedOrders() {
        return preparedOrders;
    }
}