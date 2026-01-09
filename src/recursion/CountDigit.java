package recursion;

public class CountDigit {
    public static int countDigit(int num){
//        int count=0;
//        while(num>0){
//            num=num/10;
//            count++;
//        }
//        return count;
        if(num==0){
            return 0;
        }
        return countDigit(num/10)+1;
    }
    public static void main(String args[]){
        System.out.println(countDigit(12345));
    }
}
