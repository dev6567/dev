
import java.util.Scanner;

class SumOfDigitsusingarray {

    public static int countDigits(int number) {
        if (number == 0) return 1; 
        int count = 0;
        while (number > 0) {
            count++;
            number /= 10;
        }
        return count;
    }

    public static int[] extractDigits(int number, int digitCount) {
        int[] digits = new int[digitCount];
        for (int i = digitCount - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }


    public static int calculateSum(int[] digits) {
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

  
        System.out.print("Enter a positive integer: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input! Please enter an integer.");
            input.close();
            return;
        }
    
        int number = input.nextInt();

  
        if (number < 0) {
            System.err.println("Invalid number! Only positive integers are allowed.");
            input.close();
            return;
        }

     
        int digitCount = countDigits(number);

      
        int[] digits = extractDigits(number, digitCount);

        int sum = calculateSum(digits);

        System.out.println("Sum of digits of " + number + " = " + sum);

        input.close();
    }
}
