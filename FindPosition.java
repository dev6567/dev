import java.util.Scanner;

public class FindPosition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {10, 20, 30, 40, 50};

        System.out.print("Enter number to find: ");
        int target = sc.nextInt();

        int position = -1; // default if not found

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                position = i; // index
                break;
            }
        }

        if (position != -1) {
            System.out.println("Element found at position: " + (position + 1)); // +1 for human-readable position
        } else {
            System.out.println("Element not found in array.");
        }

        sc.close();
    }
}
