package Searching;

public class LinearSearch {

    public static <T> int linearSearch(T[] arr, T key) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        Integer[] arr = {5, 10, 15, 20, 25};
        Integer key = 20;

        int result = linearSearch(arr, key);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}
