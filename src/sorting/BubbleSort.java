package sorting;

public class BubbleSort {

    public static <T extends Comparable<T>> void bubbleSort(T[] arr) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i].compareTo(arr[j]) > 0) {
                    T temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.println("Sorted Array:");
        for (T item : arr) {
            System.out.print(item + " ");
        }
    }

    public static void main(String[] args) {
        Integer[] arr = {8, 3, 5, 2, 9};

        bubbleSort(arr);
    }
}
