public class Task_19 {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 3; j++) {
                sum = sum + matrix[i][j];
            }
            System.out.println("Row " + (i + 1) + " sum: " + sum);
        }
    }
}