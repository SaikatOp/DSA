package sorting;

public class SelectionSort {
    public static <T extends Comparable<T>> void selectionSort(T[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[min].compareTo(arr[j]) > 0) {
                    min = j;
                }
            }
            T temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }

        System.out.println("Sorted Array:");
        for (T item : arr) {
            System.out.print(item + " ");
        }
    }

    public static void main(String[] args) {
        Integer[] arr = {64, 25, 12, 22, 11};

        selectionSort(arr);
    }
}
