public class harsh {
    public static void main(String[] args) {
        int num=284;
        int prod=1;
        int sum=0;
        int dig;
        while(num!=0){
            dig=num%10;
            prod*=dig;
            sum+=dig;
            num=num/10;
        }
        
        System.out.print(prod);
        System.out.println();
        System.out.print(sum);
        System.out.println();

        System.out.print(prod-sum);
    }
}
