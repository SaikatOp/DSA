package recursion;

public class Factorial {
    public static int fact(int num){
//        int fact_num=1;
//        for(int i=1;i<=num;i++){
//            fact_num=fact_num*i;
//        }
//        return fact_num;
        if(num==0 || num==1){
            return 1;
        }
        return num*fact(num-1);
    }
    public static void main(String args[]){
        int result=fact(5);
        System.out.println(result);
    }
}
