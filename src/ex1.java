import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите доход за месяц (SEK): ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Ошибка: введите число.");
            scanner.close();
            return;
        }

        double income = scanner.nextDouble();

        if (income < 0) {
            System.out.println("Ошибка: доход не может быть отрицательным.");
            scanner.close();
            return;
        }

        double taxRate;
        if (income <= 18_800) {
            taxRate = 0.11;
        } else if (income <= 468_700) {
            taxRate = 0.20;
        } else if (income <= 675_700) {
            taxRate = 0.32;
        } else {
            taxRate = 0.40;
        }

        double tax = income * taxRate;
        double net = income - tax;

        System.out.println("Ставка налога: " + (int)(taxRate * 100) + "%");
        System.out.printf("Налог: %.2f SEK%n", tax);
        System.out.printf("Итоговая сумма после налога: %.2f SEK%n", net);

        scanner.close();
    }
}