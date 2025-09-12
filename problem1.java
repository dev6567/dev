public class problem1{
    public static void main(String[] args) {
       int[] arr = {1,2,3,4,5,6};
       int index=0;
       int sum=0;
       while(index<arr.length){
        // System.out.print(arr[index]);
        sum+=arr[index];
        index++;
        // System.out.print(sum);
       } 
       double average = (double)sum/arr.length;  //cast int to double//
       System.out.println();
       System.out.println(sum);
       System.out.println(average);
    }
}