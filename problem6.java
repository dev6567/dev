public class problem6 {
    public static void main(String[] args) {
        System.out.print("Welcome to the reversal of the array......");
        int[] numArray=arrayUtility.inputArray();
        reverse(numArray);
        System.out.print("Your reversed array is......");
        arrayUtility.displayArray(numArray);
       
    }
    public static void reverse(int[] arr){
        int i=0;
        while(i<arr.length/2){
            int swap=arr[i];
            arr[i]=arr[(arr.length-1)-i];
            arr[(arr.length-1)-i]=swap;
            i++;
        }
    }
}
