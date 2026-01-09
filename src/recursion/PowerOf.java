package recursion;

import java.util.Scanner;

public class PowerOf {
    public static int powerOf(int base,int power){
//        int num=1;
//        for(int i=1;i<=power;i++){
//            num=num*base;
//        }
//        return num;
        if(power==0){
            return 1;
        }
        return base*powerOf(base, power-1);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the base : ");
        int base=sc.nextInt();
        System.out.println("Enter the power : ");
        int power=sc.nextInt();
        System.out.println(powerOf(base,power));
    }
}
