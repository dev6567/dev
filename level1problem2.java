//level -1 problem 2
import java.util.Scanner;

class MatrixSum {

    
    public static int[][] inputMatrix(Scanner input, int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                while (!input.hasNextInt()) {
                    System.err.print("Invalid input! Please enter an integer: ");
                    input.next(); 
                }
                matrix[i][j] = input.nextInt();
            }
        }
        return matrix;
    }

    public static void displayMatrix(int[][] matrix) {
        System.out.println("\nMatrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

   
    public static int calculateSum(int[][] matrix) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
            }
        }
        return sum;
    }

   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

       
        System.out.print("Enter number of rows: ");
        while (!input.hasNextInt()) {
            System.err.print("Invalid input! Rows must be an integer: ");
            input.next();
        }
        int rows = input.nextInt();

       
        System.out.print("Enter number of columns: ");
        while (!input.hasNextInt()) {
            System.err.print("Invalid input! Columns must be an integer: ");
            input.next();
        }
        int cols = input.nextInt();

       
        if (rows <= 0 || cols <= 0) {
            System.err.println("Invalid size! Rows and columns must be positive.");
            input.close();
            return;
        }

        
        int[][] matrix = inputMatrix(input, rows, cols);

       
        displayMatrix(matrix);

        int sum = calculateSum(matrix);

      
        System.out.println("\nSum of all elements in the matrix = " + sum);

        input.close();
    }
}
