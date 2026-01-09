package sorting;

public class MergeSort {
    public static <T extends Comparable<T>> void divide(T[] arr, int si, int ei) {
        if (si >= ei) {
            return;
        }

        int mid = si + (ei - si) / 2;

        divide(arr, si, mid);
        divide(arr, mid + 1, ei);
        conquer(arr, si, mid, ei);
    }

    public static <T extends Comparable<T>> void conquer(T[] arr, int si, int mid, int ei) {
        Object[] merged = new Object[ei - si + 1];

        int idx1 = si;
        int idx2 = mid + 1;
        int x = 0;

        while (idx1 <= mid && idx2 <= ei) {
            if (arr[idx1].compareTo(arr[idx2]) <= 0) {
                merged[x++] = arr[idx1++];
            } else {
                merged[x++] = arr[idx2++];
            }
        }

        while (idx1 <= mid) {
            merged[x++] = arr[idx1++];
        }

        while (idx2 <= ei) {
            merged[x++] = arr[idx2++];
        }

        for (int i = 0, j = si; i < merged.length; i++, j++) {
            arr[j] = (T) merged[i];
        }
    }

    public static void main(String[] args) {
        Integer[] arr = {6, 3, 9, 5, 2, 8};

        divide(arr, 0, arr.length - 1);

        for (Integer num : arr) {
            System.out.print(num + " ");
        }
    }
}
