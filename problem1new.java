public class problem1new {
    public static void main(String[] args) {
        // Scanner scanner = new Scanner(System.in);
        int[] numArray = arrayUtility.inputArray();
        long sum=sum(numArray);
        int average=average(numArray);
        System.out.print("The sum of the array is: "+sum);
        System.out.print("The avg of the array is: "+average);
       
        }
        public static long sum(int[] numArray){
            long sum=0;
            int i=0;
            while(i<numArray.length){
                sum+=numArray[i];
                i++;
            }
            return sum;
        }
        public static int average(int[] numArray){
            long sum = sum(numArray);
            int avg=(int)sum/numArray.length;
            return avg;
        }

    }







    

