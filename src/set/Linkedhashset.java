package set;

import java.util.LinkedHashSet;

public class Linkedhashset {
    public static void main(String[] args) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        set.add(10);
        set.add(30);
        set.add(20);
        set.add(10);
        set.add(40);
        System.out.println("Size: " + set.size());
        System.out.println("Contains 20? " + set.contains(20));
        set.remove(30);
        System.out.println("Is Empty? " + set.isEmpty());
        System.out.println("Elements: " + set);
        set.clear();
        System.out.println("After clear, Is Empty? " + set.isEmpty());
    }
}
