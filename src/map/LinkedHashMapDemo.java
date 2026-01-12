package map;
import java.util.Map;
import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
    public static void main(String[] args) {

        Map<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Apple");
        map.put(3, "Mango");
        map.put(2, "Banana");
        map.put(2, "Orange");

        System.out.println("Size: " + map.size());
        System.out.println("Get key 3: " + map.get(3));
        System.out.println("Contains key 1: " + map.containsKey(1));
        System.out.println("Contains value Mango: " + map.containsValue("Mango"));

        map.remove(3);

        System.out.println("Map: " + map);
        System.out.println("Is Empty: " + map.isEmpty());

        map.clear();

        System.out.println("After clear Is Empty: " + map.isEmpty());
    }
}

