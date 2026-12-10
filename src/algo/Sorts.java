package algo;

import java.util.Comparator;

// The five sorting algorithms. Each one sorts the array in place.
public class Sorts {

    // Shortcuts for types that can compare themselves (Integer, String, ...)
    public static <T extends Comparable<T>> void bubbleSort(T[] a) { bubbleSort(a, Comparator.naturalOrder()); }
    public static <T extends Comparable<T>> void selectionSort(T[] a) { selectionSort(a, Comparator.naturalOrder()); }
    public static <T extends Comparable<T>> void insertionSort(T[] a) { insertionSort(a, Comparator.naturalOrder()); }
    public static <T extends Comparable<T>> void mergeSort(T[] a) { mergeSort(a, Comparator.naturalOrder()); }
    public static <T extends Comparable<T>> void quickSort(T[] a) { quickSort(a, Comparator.naturalOrder()); }

    // Bubble sort: swap neighbors that are out of order. Time O(n^2), best O(n), space O(1)
    public static <T> void bubbleSort(T[] a, Comparator<T> cmp) {
        check(a, cmp);
        for (int i = 0; i < a.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (cmp.compare(a[j], a[j + 1]) > 0) {
                    swap(a, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) break; // already sorted
        }
    }

    // Selection sort: move the smallest item to the front. Time O(n^2), space O(1)
    public static <T> void selectionSort(T[] a, Comparator<T> cmp) {
        check(a, cmp);
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (cmp.compare(a[j], a[min]) < 0) min = j;
            }
            swap(a, i, min);
        }
    }

    // Insertion sort: insert each item into the sorted part on its left. Time O(n^2), best O(n), space O(1)
    public static <T> void insertionSort(T[] a, Comparator<T> cmp) {
        check(a, cmp);
        for (int i = 1; i < a.length; i++) {
            T item = a[i];
            int j = i - 1;
            while (j >= 0 && cmp.compare(a[j], item) > 0) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = item;
        }
    }

    // Merge sort: sort each half, then merge them. Time O(n log n), space O(n)
    public static <T> void mergeSort(T[] a, Comparator<T> cmp) {
        check(a, cmp);
        mergeSort(a, a.clone(), 0, a.length - 1, cmp);
    }

    private static <T> void mergeSort(T[] a, T[] temp, int lo, int hi, Comparator<T> cmp) {
        if (lo >= hi) return;
        int mid = (lo + hi) / 2;
        mergeSort(a, temp, lo, mid, cmp);
        mergeSort(a, temp, mid + 1, hi, cmp);

        for (int k = lo; k <= hi; k++) temp[k] = a[k];
        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid || (j <= hi && cmp.compare(temp[j], temp[i]) < 0)) a[k] = temp[j++];
            else a[k] = temp[i++];
        }
    }

    // Quick sort: smaller items go left of the pivot, larger go right. Time O(n log n), worst O(n^2), space O(log n)
    public static <T> void quickSort(T[] a, Comparator<T> cmp) {
        check(a, cmp);
        quickSort(a, 0, a.length - 1, cmp);
    }

    private static <T> void quickSort(T[] a, int lo, int hi, Comparator<T> cmp) {
        if (lo >= hi) return;
        swap(a, (lo + hi) / 2, hi); // middle item is the pivot
        int p = lo;
        for (int j = lo; j < hi; j++) {
            if (cmp.compare(a[j], a[hi]) < 0) swap(a, p++, j);
        }
        swap(a, p, hi);
        quickSort(a, lo, p - 1, cmp);
        quickSort(a, p + 1, hi, cmp);
    }

    private static <T> void swap(T[] a, int i, int j) {
        T temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    private static <T> void check(T[] a, Comparator<T> cmp) {
        if (a == null || cmp == null) throw new IllegalArgumentException("Array and comparator must not be null.");
    }
}
