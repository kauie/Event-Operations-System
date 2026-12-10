package algo;

import java.util.Comparator;

// The three searching algorithms. Each returns the index found, or -1 if not found.
// If the key appears more than once, the lowest index is returned.
// Binary search only works on SORTED data (use isSorted to check).
public class Searches {

    // Shortcuts for types that can compare themselves (Integer, String, ...)
    public static <T extends Comparable<T>> int sequentialSearch(T[] a, T key) { return sequentialSearch(a, key, Comparator.naturalOrder()); }
    public static <T extends Comparable<T>> int binarySearchIterative(T[] a, T key) { return binarySearchIterative(a, key, Comparator.naturalOrder()); }
    public static <T extends Comparable<T>> int binarySearchRecursive(T[] a, T key) { return binarySearchRecursive(a, key, Comparator.naturalOrder()); }
    public static <T extends Comparable<T>> boolean isSorted(T[] a) { return isSorted(a, Comparator.naturalOrder()); }

    // Sequential search: check every item. Works on any data. Time O(n), space O(1)
    public static <T> int sequentialSearch(T[] a, T key, Comparator<T> cmp) {
        check(a, key, cmp);
        for (int i = 0; i < a.length; i++) {
            if (cmp.compare(a[i], key) == 0) return i;
        }
        return -1;
    }

    // Binary search (loop): check the middle, then keep the left or right half. Time O(log n), space O(1)
    public static <T> int binarySearchIterative(T[] a, T key, Comparator<T> cmp) {
        check(a, key, cmp);
        int lo = 0, hi = a.length - 1, found = -1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            int c = cmp.compare(a[mid], key);
            if (c == 0) {
                found = mid; // keep looking left for a lower index
                hi = mid - 1;
            } else if (c < 0) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return found;
    }

    // Binary search (recursive): the method calls itself. Time O(log n), space O(log n)
    public static <T> int binarySearchRecursive(T[] a, T key, Comparator<T> cmp) {
        check(a, key, cmp);
        return search(a, key, 0, a.length - 1, cmp);
    }

    private static <T> int search(T[] a, T key, int lo, int hi, Comparator<T> cmp) {
        if (lo > hi) return -1;
        int mid = (lo + hi) / 2;
        int c = cmp.compare(a[mid], key);
        if (c < 0) return search(a, key, mid + 1, hi, cmp);
        if (c > 0) return search(a, key, lo, mid - 1, cmp);
        int left = search(a, key, lo, mid - 1, cmp); // look left for a lower index
        return left != -1 ? left : mid;
    }

    // True if the array is sorted from smallest to largest.
    public static <T> boolean isSorted(T[] a, Comparator<T> cmp) {
        if (a == null || cmp == null) throw new IllegalArgumentException("Array and comparator must not be null.");
        for (int i = 1; i < a.length; i++) {
            if (cmp.compare(a[i - 1], a[i]) > 0) return false;
        }
        return true;
    }

    private static <T> void check(T[] a, T key, Comparator<T> cmp) {
        if (a == null || key == null || cmp == null) throw new IllegalArgumentException("Array, key and comparator must not be null.");
    }
}
