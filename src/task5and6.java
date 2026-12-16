import java.util.Scanner;
public class task5and6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Task 5
        int[] prices = new int[5];
        int total = 0;

        System.out.println("Enter 5 item prices:");

        for (int i = 0; i < 5; i++) {
            prices[i] = input.nextInt();
            total += prices[i];
        }

        double average = (double) total / 5;

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);


        // Task 6
        int[] scores = new int[6];
        int passed = 0;

        System.out.println("Enter 6 scores (0-100):");

        for (int i = 0; i < 6; i++) {
            scores[i] = input.nextInt();

            if (scores[i] >= 60) {
                passed++;
            }
        }

        System.out.println("Passed: " + passed);

        input.close();
    }
}