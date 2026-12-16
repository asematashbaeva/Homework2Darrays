import java.util.Scanner;

public class task1and2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Task 1
        int[] arr = {2, 4, 6, 8, 1, 3, 5, 7};

        int sum = 0;

        for (int i = 1; i < arr.length; i += 2) {
            sum += arr[i];
        }

        System.out.println("Sum: " + sum);


        // Task 2
        int[] numbers = new int[10];
        int count = 0;

        System.out.println("Enter 10 integers:");

        for (int i = 0; i < 10; i++) {
            numbers[i] = input.nextInt();

            if (numbers[i] % 3 == 0) {
                count++;
            }
        }

        System.out.println("Count: " + count);

        input.close();
    }
}