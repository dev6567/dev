public class problem3new {
    public static void main(String[] args) {
        int[] numArray = arrayUtility.inputArray();
        int max = max(numArray);
        int min = min(numArray);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }

    public static int max(int[] numArray){
        if(numArray.length == 0){
            return Integer.MIN_VALUE;
        }
        int max = numArray[0];
        int i = 1;
        while(i < numArray.length){
            if(max < numArray[i]){
                max = numArray[i];
            }
            i++;
        }
        return max;
    }

    public static int min(int[] numArray){
        if(numArray.length == 0){
            return Integer.MAX_VALUE;
        }
        int min = numArray[0];
        int i = 1;
        while(i < numArray.length){
            if(min > numArray[i]){
                min = numArray[i];
            }
            i++;
        }
        return min;
    }
}

