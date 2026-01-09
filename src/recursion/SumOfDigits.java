package recursion;

public class SumOfDigits {
    public static int sumOfDigit(int num){
//        int sum=0;
//        while(num>0){
//            int rem=num%10;
//            sum=sum+rem;
//            num=num/10;
//        }
//        return sum;
        if(num==0){
            return 0;
        }
        return sumOfDigit(num/10)+(num%10);
    }
    public static void main(String args[]){
        int result=sumOfDigit(12345);
        System.out.println(result);
    }
}
