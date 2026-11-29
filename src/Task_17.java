public class Task_17 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 2, 4, 6};
        int[] doubled = new int[6];
        for (int i = 0; i < arr.length; i++) {
            doubled[i] = arr[i] * 2;
        }
        System.out.print("Original: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.print("Doubled: ");
        for (int i = 0; i < doubled.length; i++) {
            System.out.print(doubled[i] + " ");
        }
        System.out.println();
    }
}