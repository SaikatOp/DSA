package recursion;

public class PrintNthNaturalNumber {
    public static void printN(int n){
//        for(int i=1;i<=n;i++){
//            System.out.print(i+" ");
//        }
        if(n==0){
            return ;
        }
        printN(n-1);
        System.out.print(n+" ");
    }
    public static void main(String args[]){
        printN(10);
    }
}
