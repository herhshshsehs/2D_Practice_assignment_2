import java.util.Scanner;

public class Task_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 2, 8, 2, 7, 1, 9, 4};
        System.out.print("Enter a value to search: ");
        int value = sc.nextInt();
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Index: " + index);
        }
    }
}