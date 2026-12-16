public class task7and8 {
    public static void main(String[] args) {

        // Task 7
        int[] arr = {1, 3, 5, 2, 4, 6};
        int[] doubled = new int[6];

        for (int i = 0; i < arr.length; i++) {
            doubled[i] = arr[i] * 2;
        }

        System.out.print("First array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.print("\nDoubled array: ");
        for (int i = 0; i < doubled.length; i++) {
            System.out.print(doubled[i] + " ");
        }

        // Task 8
        int[] arr1 = {1, 2, 3, 4, 5, 6};
        int[] arr2 = {1, 8, 3, 9, 5, 7};

        int count = 0;

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] == arr2[i]) {
                count++;
            }
        }

        System.out.println("\nMatches: " + count);
    }
}