package Searching;

public class BinarySearch {

    public static <T extends Comparable<T>> int binarySearch(T[] arr, T key) {

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            int result = arr[mid].compareTo(key);

            if (result == 0) {
                return mid;
            }
            else if (result < 0) {
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        Integer[] arr = {10, 20, 30, 40, 50};
        Integer key = 40;

        int index = binarySearch(arr, key);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
