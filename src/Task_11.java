public class Task_11 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 1, 3, 5, 7};
        int sum = 0;
        for (int i = 1; i < arr.length; i += 2) {
            sum = sum + arr[i];
        }
        System.out.println("Sum: " + sum);
    }
}