package algo;
import java.util.Comparator;

public class Searches {

    private Searches() {
        
    }

    //Shortcuts for comparable types (integer, string, etc)

    public static <T extends Comparable<T>> int sequentialSearch(T[] a, T key) {
        return sequentialSearch(a, key, Comparator.naturalOrder());
    }

    public static <T extends Comparable<T>> int binarySearchIterative(T[] a, T key) {
        return binarySearchIterative(a, key, Comparator.naturalOrder());
    }

    public static <T extends Comparable<T>> int binarySearchRecursive(T[] a, T key) {
        return binarySearchRecursive(a, key, Comparator.naturalOrder());
    }

    public static <T extends Comparable<T>> boolean isSorted(T[] a) {
        return isSorted(a, Comparator.naturalOrder());
    }

    //Sequential (linear search)
    public static <T> int sequentialSearch(T[] a, T key, Comparator<T> cmp) {
        validate(a, key, cmp);
        for (int i = 0; i < a.length; i++) {
            if (cmp.compare(a[i], key) == 0) {
                return i;
            }
        }
        return -1;
    }

    //Binary search, iterative (a loop). Requires sorted data.
    public static <T> int binarySearchIterative(T[] a, T key, Comparator<T> cmp) {
        validate(a, key, cmp);
        int lo = 0;
        int hi = a.length - 1;
        int result = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int c = cmp.compare(a[mid], key);
            if (c == 0) {
                result = mid;
                hi = mid - 1;
            } else if (c < 0) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return result;
    }

    // 3. Binary search, recursive (the method calls itself). Requires sorted data.
    public static <T> int binarySearchRecursive(T[] a, T key, Comparator<T> cmp) {
        validate(a, key, cmp);
        return binaryRec(a, key, 0, a.length - 1, cmp);
    }

    private static <T> int binaryRec(T[] a, T key, int lo, int hi, Comparator<T> cmp) {
        if (lo > hi) {
            return -1;
        }
        int mid = lo + (hi - lo) / 2;
        int c = cmp.compare(a[mid], key);
        if (c < 0) {
            return binaryRec(a, key, mid + 1, hi, cmp);
        }
        if (c > 0) {
            return binaryRec(a, key, lo, mid - 1, cmp);
        }
        int left = binaryRec(a, key, lo, mid - 1, cmp);
        return (left != -1) ? left : mid;
    }


    public static <T> boolean isSorted(T[] a, Comparator<T> cmp) {
        if (a == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }
        if (cmp == null) {
            throw new IllegalArgumentException("Comparator must not be null.");
        }
        for (int i = 1; i < a.length; i++) {
            if (cmp.compare(a[i - 1], a[i]) > 0) {
                return false;
            }
        }
        return true;
    }

    //Invalid operation check
    private static <T> void validate(T[] a, T key, Comparator<T> cmp) {
        if (a == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }
        if (key == null) {
            throw new IllegalArgumentException("Search key must not be null.");
        }
        if (cmp == null) {
            throw new IllegalArgumentException("Comparator must not be null.");
        }
    }
}
