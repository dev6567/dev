import java.util.Scanner;

public class SumUntilNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        int sum = 0;

        do {
            System.out.print("Enter a number: ");
            number = sc.nextInt();

            if (number >= 0) {
                sum = sum + number;
            }

        } while (number >= 0);

        System.out.println("Sum of all positive numbers: " + sum);
        sc.close();
    }
}
