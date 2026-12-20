/**
 * Точка входа в программу моделирования работы ресторана.
 * Получает параметры от пользователя, запускает симуляцию и выводит отчёт.
 *
 * @author Екатерина Ершова
 */
public class Main {
    /**
     * Запускает консольное приложение моделирования работы ресторана.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        ConsoleUI consoleUI = new ConsoleUI();

        System.out.println("========== МОДЕЛИРОВАНИЕ РАБОТЫ РЕСТОРАНА ==========");

        int waiterCount = consoleUI.inputWaiters();
        int chefCount = consoleUI.inputChefs();
        int equipmentCount = consoleUI.inputStoves();
        int workTimeSeconds = consoleUI.inputWorkTime();

        Kitchen kitchen = new Kitchen(equipmentCount, 10);
        Statistics statistics = new Statistics();
        Restaurant restaurant = new Restaurant(kitchen, statistics);

        long workTimeMillis = workTimeSeconds * 1000L;
        restaurant.startRestaurant(waiterCount, chefCount, workTimeMillis);

        try {
            Thread.sleep(workTimeMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Restaurant.log("Главный поток получил сигнал прерывания.");
        } finally {
            restaurant.closeRestaurant();
        }

        System.out.println();
        statistics.printStatistics();
    }
}
