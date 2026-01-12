package collection.linkedlist;

import java.util.LinkedList;

public class CreateLinkedList {
    public static void main(String[] args) {
        LinkedList<String> fruits = new LinkedList<>();
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("mango");

        System.out.println("initial linkedlist -> "+ fruits);
        fruits.add(2, "Watermelon"); // 2
        System.out.println("after adding Watermelon => " + fruits);
        fruits.addFirst("Strawberry");
        System.out.println(" after adding Strawberry => " + fruits);
        fruits.addLast("Orange");
        System.out.println(" after adding Orange => " + fruits);

        fruits.remove(1);
        System.out.println("After remove index 1 => " + fruits);
        fruits.remove("Banana");
        System.out.println("After removing Banana => " + fruits);
        fruits.removeFirst();
        System.out.println("After removeFirst => " + fruits);
        fruits.removeLast();
        System.out.println("After removeLast => " + fruits);
        System.out.println("get(2) => " + fruits.get(2));

        System.out.println("getFirst() => " + fruits.getFirst());
        System.out.println("getLast() => " + fruits.getLast());
        System.out.println("indexOf => " + fruits.indexOf("Watermelon"));
        System.out.println("lastIndexOf => " + fruits.lastIndexOf("mango"));

    }
}
