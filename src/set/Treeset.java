package set;
import java.util.TreeSet;
public class Treeset {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();
        set.add(40);
        set.add(10);
        set.add(30);
        set.add(20);
        set.add(10);
        System.out.println("Size: " + set.size());
        System.out.println("Contains 30? " + set.contains(30));
        set.remove(20);
        System.out.println("Is Empty? " + set.isEmpty());
        System.out.println("Elements: " + set);
        set.clear();
        System.out.println("After clear, Is Empty? " + set.isEmpty());
    }
}
