
import java.util.Scanner;


public class problem2new {
    public static void main(String[] args) {
        try(Scanner scanner=new Scanner(System.in)){
        int[] numArray=arrayUtility.inputArray();
        System.out.print("Enter the number do you find:  " );
        int num=scanner.nextInt();
        int Occurences=noOfOccurences(numArray,num);
        System.out.print("Your element was found this time"+Occurences+"in the given array");
        // scanner.close();
    }
    }
    public static int noOfOccurences(int[] numArray,int num){
        int occ=0;
        int i=0;
        while(i<numArray.length){
            if(num==numArray[i]){
                occ++;
            }
            i++;
        }
       
        return occ;
    }
    
}
