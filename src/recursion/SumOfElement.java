package recursion;
import java.util.Scanner;
public class SumOfElement {
    public static int sumOfElementInArray(int arr[],int index){
//        int sum=0;
//        for(int i=0;i<arr.length;i++){
//            sum=sum+arr[i];
//        }
//        return sum;
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + sumOfElementInArray(arr, index + 1);

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = sumOfElementInArray(arr, 0);
        System.out.println(sum);

    }
}
