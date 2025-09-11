import java.util.Scanner;
public class arrayUtility {
    public static int[] inputArray()  {
        try(Scanner scanner = new Scanner(System.in)){
       System.out.print("Enter the size of an array");
        int size = scanner.nextInt();
        int[] num = new int[size];
        int i = 0;
        while(i<size){
            System.out.print("Enter the number: "+(i+1)+":");
            num[i]=scanner.nextInt();
            i++;
        }
    
        return num;
    }
    }
    //method to display array//
    public static void displayArray(int[] numArray){
        int i=0;
        while(i<numArray.length){
            System.out.print(numArray[i]+" ");
            i++;
        }
        System.out.println();
    
    }
}

