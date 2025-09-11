import java.util.Scanner;
public class problem5 {
    public static void main(String[] args) {
        try(Scanner scanner = new Scanner(System.in)){
        System.out.print("Welcome to the deletion of the array......");
        int[] numArray=arrayUtility.inputArray();
        System.out.print("Tell me the number you want to delete: ");
        int numToDelete = scanner.nextInt();
        int[] newArray=deletenumber(numArray, numToDelete);
        System.out.print("Here is the new array....");
        arrayUtility.displayArray(newArray);
        }
    }
    public static int[] deletenumber(int[] numArray,int numToDelete){
        int occ= problem2new.noOfOccurences(numArray, numToDelete);
        if (occ==0){
            return numArray;
        }
        int newsize=numArray.length-occ;
        int[] newArray=new int[newsize];
        int i=0,j=0;
        while(i<numArray.length){
            if(numArray[i]!=numToDelete){
                newArray[j]=numArray[i];
                j++;
            }
            i++;
        }
        return newArray;

    }
    
}
