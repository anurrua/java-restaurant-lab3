/**
 * Проверка работы классов Kitchen, Chef и Statistics
 * 
 * @author Татьяна Сосновских
 */
public class Main {
    public static void main(String[] args) {
        Kitchen kitchen = new Kitchen(2);

        Statistics statistics = new Statistics();

        Chef chef1 = new Chef("Повар-1", kitchen, statistics);
        Chef chef2 = new Chef("Повар-2", kitchen, statistics);
        Chef chef3 = new Chef("Повар-3", kitchen, statistics);

        Thread thread1 = new Thread(chef1);
        Thread thread2 = new Thread(chef2);
        Thread thread3 = new Thread(chef3);

        thread1.start();
        thread2.start();
        thread3.start();

        int totalOrders = 5;

        try {
            kitchen.getOrders().put(new Order(1, "Пицца"));
            kitchen.getOrders().put(new Order(2, "Паста"));
            kitchen.getOrders().put(new Order(3, "Салат"));
            kitchen.getOrders().put(new Order(4, "Стейк"));
            kitchen.getOrders().put(new Order(5, "Суп"));

            System.out.println("Все заказы добавлены");

            while (statistics.getPreparedOrders() < totalOrders) {
                Thread.sleep(100);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        thread1.interrupt();
        thread2.interrupt();
        thread3.interrupt();

        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println();
        System.out.println("=== Приготовлено заказов: " + statistics.getPreparedOrders() + " ===");
    }
}