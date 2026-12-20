import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Собирает общую статистику ресторана и показатели работы каждого повара.
 * Все методы изменения и чтения синхронизированы для безопасной работы потоков.
 *
 * @author Татьяна Сосновских
 */
public class Statistics {

    private int createdOrders;
    private int preparedOrders;
    private long totalWaitingTime;
    private long totalCookingTime;
    private long simulationDurationMillis;

    private final Map<String, ChefStatistics> chefStatistics = new LinkedHashMap<>();

    private static class ChefStatistics {
        private int preparedOrders;
        private long cookingTime;

        private void add(long duration) {
            preparedOrders++;
            cookingTime += duration;
        }
    }

    /**
     * Увеличивает счётчик принятых официантами заказов на единицу.
     */
    public synchronized void recordCreated() {
        createdOrders++;
    }

    /**
     * Устанавливает общую длительность симуляции для расчёта загрузки поваров.
     *
     * @param durationMillis длительность работы ресторана в миллисекундах
     */
    public synchronized void setSimulationDurationMillis(long durationMillis) {
        this.simulationDurationMillis = Math.max(1L, durationMillis);
    }

    /**
     * Регистрирует выполненный заказ и обновляет показатели конкретного повара.
     *
     * @param chefName    имя повара, выполнившего заказ
     * @param waitingTime время ожидания заказа в очереди в миллисекундах
     * @param cookingTime фактическое время приготовления в миллисекундах
     */
    public synchronized void recordPrepared(
            String chefName, long waitingTime, long cookingTime) {
        preparedOrders++;
        long safeWait = Math.max(0L, waitingTime);
        long safeCook = Math.max(0L, cookingTime);
        totalWaitingTime += safeWait;
        totalCookingTime += safeCook;

        ChefStatistics chef = chefStatistics.computeIfAbsent(
                chefName, key -> new ChefStatistics());
        chef.add(safeCook);
    }

    /**
     * Возвращает общее количество принятых заказов.
     *
     * @return число созданных заказов
     */
    public synchronized int getCreatedOrders() {
        return createdOrders;
    }

    /**
     * Возвращает общее количество приготовленных заказов.
     *
     * @return число выполненных заказов
     */
    public synchronized int getPreparedOrders() {
        return preparedOrders;
    }

    /**
     * Формирует и выводит в консоль итоговый отчёт по результатам симуляции.
     */
    public synchronized void printStatistics() {
        System.out.println("========== ИТОГОВЫЙ ОТЧЁТ ==========");
        System.out.println("Принято заказов: " + createdOrders);
        System.out.println("Приготовлено заказов: " + preparedOrders);

        if (preparedOrders > 0) {
            System.out.printf("Среднее время ожидания заказа: %.2f мс%n",
                    (double) totalWaitingTime / preparedOrders);
            System.out.printf("Среднее время приготовления заказа: %.2f мс%n",
                    (double) totalCookingTime / preparedOrders);
        } else {
            System.out.println("Среднее время ожидания заказа: нет данных");
        }

        System.out.println();
        System.out.println("Загрузка поваров:");

        if (chefStatistics.isEmpty()) {
            System.out.println("Нет данных о работе поваров.");
        } else {
            for (Map.Entry<String, ChefStatistics> entry : chefStatistics.entrySet()) {
                ChefStatistics chef = entry.getValue();
                double utilization = simulationDurationMillis > 0
                        ? (chef.cookingTime * 100.0) / simulationDurationMillis
                        : 0.0;
                System.out.printf(
                        "%s: приготовлено заказов — %d, время работы с оборудованием — %d мс (загрузка: %.1f%%)%n",
                        entry.getKey(), chef.preparedOrders, chef.cookingTime, utilization);
            }
        }

        System.out.println("====================================");
    }
}
