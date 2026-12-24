import java.util.Random;

public class ex3 {
    public static void main(String[] args) {
        Random random = new Random();
        int[] expenses = new int[7];

        for (int i = 0; i < expenses.length; i++) {
            expenses[i] = 2000 + random.nextInt(5001);
        }

        System.out.println("Траты за неделю (SEK):");
        int total = 0;
        for (int i = 0; i < expenses.length; i++) {
            System.out.println("День " + (i + 1) + ": " + expenses[i]);
            total += expenses[i];
        }

        System.out.println("\nОбщая сумма трат: " + total + " SEK");
        System.out.printf("Средняя трата в день: %.2f SEK%n", (double) total / expenses.length);
    }
}