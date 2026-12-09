package algo;
import java.util.Comparator;

public class Sorts {

    private Sorts() {
    }


    public static <T extends Comparable<T>> void bubbleSort(T[] a) {
        bubbleSort(a, Comparator.naturalOrder());
    }

    public static <T extends Comparable<T>> void selectionSort(T[] a) {
        selectionSort(a, Comparator.naturalOrder());
    }

    public static <T extends Comparable<T>> void insertionSort(T[] a) {
        insertionSort(a, Comparator.naturalOrder());
    }

    public static <T extends Comparable<T>> void mergeSort(T[] a) {
        mergeSort(a, Comparator.naturalOrder());
    }

    public static <T extends Comparable<T>> void quickSort(T[] a) {
        quickSort(a, Comparator.naturalOrder());
    }

    //Bubble Sort
    public static <T> void bubbleSort(T[] a, Comparator<T> cmp) {
        validate(a, cmp);
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (cmp.compare(a[j], a[j + 1]) > 0) {
                    swap(a, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break; // already sorted
            }
        }
    }

    //Selection Sort
    public static <T> void selectionSort(T[] a, Comparator<T> cmp) {
        validate(a, cmp);
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (cmp.compare(a[j], a[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(a, i, minIndex);
            }
        }
    }

    //Insertion Sort
    public static <T> void insertionSort(T[] a, Comparator<T> cmp) {
        validate(a, cmp);
        for (int i = 1; i < a.length; i++) {
            T key = a[i];
            int j = i - 1;
            while (j >= 0 && cmp.compare(a[j], key) > 0) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    //Merge Sort
    public static <T> void mergeSort(T[] a, Comparator<T> cmp) {
        validate(a, cmp);
        if (a.length < 2) {
            return;
        }
        T[] aux = a.clone();
        mergeSort(a, aux, 0, a.length - 1, cmp);
    }

    private static <T> void mergeSort(T[] a, T[] aux, int lo, int hi, Comparator<T> cmp) {
        if (lo >= hi) {
            return; //0 or 1 element, already sorted
        }
        int mid = lo + (hi - lo) / 2;
        mergeSort(a, aux, lo, mid, cmp);
        mergeSort(a, aux, mid + 1, hi, cmp);
        merge(a, aux, lo, mid, hi, cmp);
    }

    private static <T> void merge(T[] a, T[] aux, int lo, int mid, int hi, Comparator<T> cmp) {
        for (int k = lo; k <= hi; k++) {
            aux[k] = a[k];
        }
        int i = lo;      //next item in the left half
        int j = mid + 1; //next item in the right half
        for (int k = lo; k <= hi; k++) {
            if (i > mid) {
                a[k] = aux[j++];
            } else if (j > hi) {
                a[k] = aux[i++];
            } else if (cmp.compare(aux[j], aux[i]) < 0) {
                a[k] = aux[j++]; //right is strictly smaller
            } else {
                a[k] = aux[i++]; //left is smaller or equal
            }
        }
    }

    //Quick Sort
    public static <T> void quickSort(T[] a, Comparator<T> cmp) {
        validate(a, cmp);
        quickSort(a, 0, a.length - 1, cmp);
    }

    private static <T> void quickSort(T[] a, int lo, int hi, Comparator<T> cmp) {
        while (lo < hi) {
            int p = partition(a, lo, hi, cmp);
            if (p - lo < hi - p) {
                quickSort(a, lo, p - 1, cmp);
                lo = p + 1;
            } else {
                quickSort(a, p + 1, hi, cmp);
                hi = p - 1;
            }
        }
    }

    private static <T> int partition(T[] a, int lo, int hi, Comparator<T> cmp) {
        int mid = lo + (hi - lo) / 2;
        swap(a, mid, hi); // moves the pivot to the end
        T pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (cmp.compare(a[j], pivot) < 0) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi); //puts the pivot in its final place
        return i;
    }

    // Helpers
    private static <T> void swap(T[] a, int i, int j) {
        T temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    //Invalid-operation
    private static <T> void validate(T[] a, Comparator<T> cmp) {
        if (a == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }
        if (cmp == null) {
            throw new IllegalArgumentException("Comparator must not be null.");
        }
    }
}
