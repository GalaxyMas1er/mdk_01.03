import java.util.Random;
import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== Управление ракетой ===");
        System.out.println("Введите код (0–10), чтобы вернуть ракету на Землю.\n");

        int attempts = 0;

        while (true) {
            int secretCode = random.nextInt(11);
            attempts++;

            System.out.println("--- Круг №" + attempts + " ---");
            System.out.print("Введите код (0–10): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: введите целое число.\n");
                scanner.next();
                continue;
            }

            int guess = scanner.nextInt();

            if (guess < 0 || guess > 10) {
                System.out.println("Код должен быть от 0 до 10.\n");
                continue;
            }

            if (guess == secretCode) {
                System.out.println("\n\u2705 Код " + guess + " угадан! Ракета возвращается на Землю.");
                System.out.println("Понадобилось попыток: " + attempts);
                break;
            } else {
                System.out.println("\u274C Неверно! Ракета делает полный круг, код обновляется...\n");
            }
        }

        scanner.close();
    }
}