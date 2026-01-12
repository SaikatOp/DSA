package collections.arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class SortingArrayList {
    public static void main(String args[]){
        ArrayList<Integer> numbers=new ArrayList<>();
        numbers.add(1);
        numbers.add(10);
        numbers.add(8);
        numbers.add(5);
        numbers.add(4);
        System.out.println(numbers);
        Collections.sort(numbers);
        System.out.println(numbers);
        Collections.reverse(numbers);
        System.out.println(numbers);
    }
}
