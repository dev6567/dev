

public class problem4 {

    public static void main(String[] args) {
        System.out.print("Welcome to the array sorting.....");
        int[] newArray=arrayUtility.inputArray();
        boolean isInc=isIncreasing(newArray);
        boolean isDec=isDecreasing(newArray);
        if(isInc || isDec){
            System.out.print("Your array is sorted...");
        }
        else{
            System.out.print("Your array is not sorted..");
        }
    }
    public static boolean isIncreasing(int[] newArray){
        int i=1;
        while(i<newArray.length){
            if(newArray[i]<newArray[i-1]){
                return false;

            }
            i++;
        }
        return true;
    }
    public static boolean isDecreasing(int[] newArray){
         int i=1;
        while(i<newArray.length){
            if(newArray[i]>newArray[i-1]){
                return false;

            }
            i++;
        }
        return true;
    }
}
