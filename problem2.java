public class problem2 {
    public static void main(String[] args) {
        int[] arr={1,1,1,2,2,5,6,7,4,4};
        int exp=1;
        int indexes=0;
        int count=0;
        while(indexes<arr.length){
            if(exp==arr[indexes]){
            count++;
        }
        indexes++;
    }
    System.out.print("number targetd is: "+exp+"No. of occurences is: "+count);
}
}
