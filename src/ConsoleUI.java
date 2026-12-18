import java.util.Scanner;

/**
 * Класс ConsoleUI отвечает за взаимодействие с пользователем через консоль.
 *
 * @author Анна Капина
 */
public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);

    public int inputWaiters() {
        return inputPositiveNumber("Введите количество официантов:");
    }

    public int inputChefs() {
        return inputPositiveNumber("Введите количество поваров:");
    }

    public int inputStoves() {
        return inputPositiveNumber("Введите количество единиц кухонного оборудования (плит):");
    }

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
