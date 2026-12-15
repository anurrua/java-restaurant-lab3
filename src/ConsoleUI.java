import java.util.Scanner;

/**
 * Класс ConsoleUI отвечает за взаимодействие
 * с пользователем через консоль
 * Запрашивает параметры моделирования работы ресторана:
 * количество официантов, поваров, плит и время работы
 *
 * @author Анна Капина
 */
public class ConsoleUI {

    /** Сканер для чтения данных пользователя */
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Запрашивает количество официантов
     *
     * @return количество официантов
     */
    public int inputWaiters() {
        return inputPositiveNumber("Введите количество официантов:");
    }

    /**
     * Запрашивает количество поваров
     *
     * @return количество поваров
     */
    public int inputChefs() {
        return inputPositiveNumber("Введите количество поваров:");
    }

    /**
     * Запрашивает количество плит
     *
     * @return количество плит
     */
    public int inputStoves() {
        return inputPositiveNumber("Введите количество плит:");
    }

    /**
     * Запрашивает время работы ресторана
     *
     * @return время работы в секундах
     */
    public int inputWorkTime() {
        return inputPositiveNumber(
                "Введите время работы ресторана (в секундах):"
        );
    }

    /**
     * Запрашивает положительное целое число
     * Повторяет запрос при неправильном вводе
     *
     * @param message сообщение для пользователя
     * @return введенное положительное число
     */
    private int inputPositiveNumber(String message) {
        while (true) {
            System.out.println(message);
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                if (number > 0) {
                    return number;
                }
            } else {
                scanner.next();
            }
            System.out.println(
                    "Ошибка! Введите целое положительное число"
            );
        }
    }
}
