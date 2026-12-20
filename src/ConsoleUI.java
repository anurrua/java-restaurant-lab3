import java.util.Scanner;

/**
 * Класс ConsoleUI отвечает за взаимодействие с пользователем через консоль.
 *
 * @author Анна Капина
 */
public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Запрашивает у пользователя количество официантов.
     *
     * @return целое положительное число официантов
     */
    public int inputWaiters() {
        return inputPositiveNumber("Введите количество официантов:");
    }

    /**
     * Запрашивает у пользователя количество поваров.
     *
     * @return целое положительное число поваров
     */
    public int inputChefs() {
        return inputPositiveNumber("Введите количество поваров:");
    }

    /**
     * Запрашивает у пользователя количество единиц кухонного оборудования.
     *
     * @return целое положительное число единиц оборудования
     */
    public int inputStoves() {
        return inputPositiveNumber("Введите количество единиц кухонного оборудования (плит):");
    }

    /**
     * Запрашивает у пользователя длительность работы ресторана.
     *
     * @return время работы в секундах
     */
    public int inputWorkTime() {
        return inputPositiveNumber("Введите время работы ресторана (в секундах):");
    }
    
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
            System.out.println("Ошибка! Введите целое положительное число.");
        }
    }
}
