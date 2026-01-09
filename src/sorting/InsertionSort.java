package sorting;

public class InsertionSort {

    public static <T extends Comparable<T>> void insertionSort(T[] arr) {

        for (int i = 1; i < arr.length; i++) {
            T key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].compareTo(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println("Sorted Array:");
        for (T item : arr) {
            System.out.print(item + " ");
        }
    }

    public static void main(String[] args) {
        Integer[] arr = {8, 3, 5, 2, 9};

        insertionSort(arr);
    }
}
