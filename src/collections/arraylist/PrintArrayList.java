package collections.arraylist;

import java.util.ArrayList;
import java.util.Iterator;

public class PrintArrayList {
    public static void main(String args[]){
        ArrayList<String> al=new ArrayList<String>();
        al.add("Banana");
        al.add("Apple");
        al.add("Mango");
        al.add("Pineapple");
        al.add("Orange");
        //print element
        System.out.println(al);
        //print all the element by using for each
        System.out.println("print all the element by using for each");
        for(String a:al){
            System.out.print(a+" ");
        }
        System.out.println();
        //print all the element by using for loop
        System.out.println("print all the element by using for loop");
        for(int i=0;i<al.size();i++){
            System.out.print(al.get(i)+" ");
        }
        System.out.println();
        //print all the element by using iterator
        System.out.println("print all the element by using iterator");
        Iterator<String> iterator = al.iterator();
        while (iterator.hasNext()) {
            String a = iterator.next(); // no need to cast
            System.out.print(a+" ");
        }
        //remove
        al.remove("Orange");
        System.out.println(al);
        al.remove(3);
        System.out.println(al);
        //removeAll
        ArrayList<String> subArray=new ArrayList<String>();
        subArray.add("Banana");
        subArray.add("Apple");
        al.removeAll(subArray);
        System.out.println(al);
        //remove the element using clear method
        al.clear();
        System.out.println(al);

    }
}
