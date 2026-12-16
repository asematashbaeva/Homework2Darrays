import java.util.Scanner;

public class task3and4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Task 3
        int[] arr = new int[8];

        System.out.println("Enter 8 integers:");

        for (int i = 0; i < 8; i++) {
            arr[i] = input.nextInt();
        }

        System.out.println("Enter value to search:");
        int value = input.nextInt();

        int index = -1;

        for (int i = 0; i < 8; i++) {
            if (arr[i] == value) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Index: " + index);
        } else {
            System.out.println("Not found");
        }


        // Task 4
        int[] numbers = new int[7];

        System.out.println("Enter 7 integers:");

        for (int i = 0; i < 7; i++) {
            numbers[i] = input.nextInt();
        }

        System.out.println("Enter limit:");
        int limit = input.nextInt();

        for (int i = 0; i < 7; i++) {
            if (numbers[i] > limit) {
                numbers[i] = limit;
            }
        }

        System.out.println("Result:");

        for (int i = 0; i < 7; i++) {
            System.out.print(numbers[i] + " ");
        }

        input.close();
    }
}
