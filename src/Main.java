
/**
 * Временный класс Main для проверки ConsoleUI.
 * Проверяет ввод параметров моделирования ресторана.
 *
 * @author Анна Капина
 */
public class Main {

    /**
     * Запускает проверку взаимодействия с пользователем.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {

        ConsoleUI consoleUI = new ConsoleUI();

        System.out.println("=== Проверка ConsoleUI ===");

        int waiters = consoleUI.inputWaiters();
        int chefs = consoleUI.inputChefs();
        int stoves = consoleUI.inputStoves();
        int workTime = consoleUI.inputWorkTime();

        System.out.println("\n=== Введённые параметры ===");
        System.out.println("Количество официантов: " + waiters);
        System.out.println("Количество поваров: " + chefs);
        System.out.println("Количество плит: " + stoves);
        System.out.println("Время работы: " + workTime + " секунд");

        System.out.println("\nПроверка ConsoleUI завершена!");
    }
}
