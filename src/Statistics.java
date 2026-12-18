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

    public synchronized void recordCreated() {
        createdOrders++;
    }

    public synchronized void setSimulationDurationMillis(long durationMillis) {
        this.simulationDurationMillis = Math.max(1L, durationMillis);
    }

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

    public synchronized int getCreatedOrders() {
        return createdOrders;
    }

    public synchronized int getPreparedOrders() {
        return preparedOrders;
    }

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
