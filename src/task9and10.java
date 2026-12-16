public class task9and10 {
    public static void main(String[] args) {

        // Task 9
        int[][] matrix1 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Task 9: Sum of each row");

        for (int i = 0; i < matrix1.length; i++) {
            int sum = 0;

            for (int j = 0; j < matrix1[i].length; j++) {
                sum += matrix1[i][j];
            }

            System.out.println(sum);
        }

        // Task 10
        int[][] matrix2 = {
                {2, 8, 3, 1},
                {9, 4, 6, 5},
                {7, 0, 11, 2}
        };

        System.out.println("Task 10: Largest number in each row");

        for (int i = 0; i < matrix2.length; i++) {
            int max = matrix2[i][0];

            for (int j = 1; j < matrix2[i].length; j++) {
                if (matrix2[i][j] > max) {
                    max = matrix2[i][j];
                }
            }

            System.out.println(max);
        }
    }
}
