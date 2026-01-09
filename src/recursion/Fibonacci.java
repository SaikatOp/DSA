package recursion;

public class Fibonacci {
    public static int fact(int num){
//        int firstValue=0;
//        int secondValue=1;
//        int count=3;
//        while(count<=num){
//            int sum=firstValue+secondValue;
//            if(count==num){
//                return sum;
//            }
//            firstValue=secondValue;
//            secondValue=sum;
//            count++;
//        }
//        return -1;
        if(num==1 ||num==2){
            return 1;
        }
        return fact(num-1)+fact(num-2);

    }
    public static void main(String args[]){
        int result=fact(10);
        System.out.println(result);
    }
}
