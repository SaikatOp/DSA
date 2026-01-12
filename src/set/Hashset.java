package set;

import java.util.HashSet;

public class Hashset {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();

        set.add("Apple");
        set.add("Banana");
        set.add("Mango");
        set.add("Apple");
        System.out.println("Size: " + set.size());
        System.out.println("Contains Mango? " + set.contains("Mango"));

        set.remove("Banana");

        System.out.println("Is Empty? " + set.isEmpty());
        System.out.println("Elements: " + set);

        set.clear();

        System.out.println("After clear, Is Empty? " + set.isEmpty());
    }
}
