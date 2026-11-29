import java.util.Scanner;

public class Task_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {4, 12, 7, 20, 3, 15, 8};
        System.out.print("Enter a limit: ");
        int limit = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > limit) {
                arr[i] = limit;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}