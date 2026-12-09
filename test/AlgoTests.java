import algo.Searches;
import algo.Sorts;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class AlgoTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testSorts();
        testSortStability();
        testSortInvalid();
        testSearches();
        testSearchInvalid();

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    // Sorting tests:
    private static void testSorts() {
        Map<String, Consumer<Integer[]>> sorters = new LinkedHashMap<>();
        sorters.put("Bubble", Sorts::bubbleSort);
        sorters.put("Selection", Sorts::selectionSort);
        sorters.put("Insertion", Sorts::insertionSort);
        sorters.put("Merge", Sorts::mergeSort);
        sorters.put("Quick", Sorts::quickSort);

        Integer[][] cases = {
                {5, 2, 9, 1, 7, 3},        // NORMAL: mixed
                {},                        // BOUNDARY: empty array
                {42},                      // BOUNDARY: one element
                {1, 2, 3, 4, 5},           // BOUNDARY: already sorted
                {5, 4, 3, 2, 1},           // BOUNDARY: reverse sorted
                {3, 1, 3, 1, 2, 2},        // BOUNDARY: duplicates
                {7, 7, 7, 7},              // BOUNDARY: all equal
                {-5, 0, -1, 10, -20}       // NORMAL: negative numbers
        };
        String[] caseNames = {"mixed", "empty", "one element", "already sorted",
                "reverse sorted", "duplicates", "all equal", "negatives"};

        for (Map.Entry<String, Consumer<Integer[]>> entry : sorters.entrySet()) {
            for (int c = 0; c < cases.length; c++) {
                Integer[] actual = cases[c].clone();
                Integer[] expected = cases[c].clone();
                Arrays.sort(expected);

                entry.getValue().accept(actual);
                check(entry.getKey() + " sort: " + caseNames[c], Arrays.equals(expected, actual));
            }
        }

        //NORMAL
        String[] words = {"pear", "apple", "fig", "banana"};
        Sorts.mergeSort(words);
        check("Merge sort: Strings (natural order)",
                Arrays.equals(new String[]{"apple", "banana", "fig", "pear"}, words));

        String[] byLength = {"pear", "apple", "fig", "banana"};
        Sorts.quickSort(byLength, Comparator.comparingInt(String::length));
        check("Quick sort: Comparator by length", byLength[0].equals("fig")
                && byLength[3].equals("banana"));

        Integer[] desc = {3, 1, 4, 1, 5};
        Sorts.insertionSort(desc, Comparator.<Integer>naturalOrder().reversed());
        check("Insertion sort: descending Comparator",
                Arrays.equals(new Integer[]{5, 4, 3, 1, 1}, desc));

        //BOUNDARY
        Integer[] big = new Integer[2000];
        java.util.Random rnd = new java.util.Random(1);
        for (int i = 0; i < big.length; i++) {
            big[i] = rnd.nextInt(500);
        }
        Integer[] expectedBig = big.clone();
        Arrays.sort(expectedBig);
        for (Map.Entry<String, Consumer<Integer[]>> entry : sorters.entrySet()) {
            Integer[] copy = big.clone();
            entry.getValue().accept(copy);
            check(entry.getKey() + " sort: 2000 random values", Arrays.equals(expectedBig, copy));
        }
    }

    //Stable sorts must keep equal keys in their original order.
    //Items are compared only by their FIRST letter.
    private static void testSortStability() {
        Comparator<String> firstLetter = Comparator.comparing(s -> s.charAt(0));
        Map<String, BiConsumer<String[], Comparator<String>>> stable = new LinkedHashMap<>();
        stable.put("Bubble", Sorts::bubbleSort);
        stable.put("Insertion", Sorts::insertionSort);
        stable.put("Merge", Sorts::mergeSort);

        for (Map.Entry<String, BiConsumer<String[], Comparator<String>>> entry : stable.entrySet()) {
            String[] data = {"b1", "a1", "b2", "a2", "b3"};
            entry.getValue().accept(data, firstLetter);
            check(entry.getKey() + " sort is stable",
                    Arrays.equals(new String[]{"a1", "a2", "b1", "b2", "b3"}, data));
        }
    }

    private static void testSortInvalid() {
        check("Bubble sort: null array throws", throwsIllegalArgument(() -> Sorts.bubbleSort((Integer[]) null)));
        check("Selection sort: null array throws", throwsIllegalArgument(() -> Sorts.selectionSort((Integer[]) null)));
        check("Insertion sort: null array throws", throwsIllegalArgument(() -> Sorts.insertionSort((Integer[]) null)));
        check("Merge sort: null array throws", throwsIllegalArgument(() -> Sorts.mergeSort((Integer[]) null)));
        check("Quick sort: null array throws", throwsIllegalArgument(() -> Sorts.quickSort((Integer[]) null)));
        check("Merge sort: null comparator throws",
                throwsIllegalArgument(() -> Sorts.mergeSort(new Integer[]{2, 1}, null)));
        check("Quick sort: null comparator throws",
                throwsIllegalArgument(() -> Sorts.quickSort(new Integer[]{2, 1}, null)));
    }

    // Searching tests
    private static void testSearches() {
        Integer[] sorted = {1, 3, 5, 7, 9, 11};

        // NORMAL: key in the middle
        check("Sequential: finds middle key", Searches.sequentialSearch(sorted, 7) == 3);
        check("Binary iterative: finds middle key", Searches.binarySearchIterative(sorted, 7) == 3);
        check("Binary recursive: finds middle key", Searches.binarySearchRecursive(sorted, 7) == 3);

        // BOUNDARY: first and last position
        check("Sequential: first key", Searches.sequentialSearch(sorted, 1) == 0);
        check("Binary iterative: first key", Searches.binarySearchIterative(sorted, 1) == 0);
        check("Binary recursive: first key", Searches.binarySearchRecursive(sorted, 1) == 0);
        check("Sequential: last key", Searches.sequentialSearch(sorted, 11) == 5);
        check("Binary iterative: last key", Searches.binarySearchIterative(sorted, 11) == 5);
        check("Binary recursive: last key", Searches.binarySearchRecursive(sorted, 11) == 5);

        // BOUNDARY: key not found (below, above, and between existing values)
        check("Sequential: not found", Searches.sequentialSearch(sorted, 4) == -1);
        check("Binary iterative: not found (between)", Searches.binarySearchIterative(sorted, 4) == -1);
        check("Binary recursive: not found (between)", Searches.binarySearchRecursive(sorted, 4) == -1);
        check("Binary iterative: not found (too small)", Searches.binarySearchIterative(sorted, 0) == -1);
        check("Binary recursive: not found (too large)", Searches.binarySearchRecursive(sorted, 99) == -1);

        // BOUNDARY: empty array and one-element array
        Integer[] empty = {};
        check("Sequential: empty array", Searches.sequentialSearch(empty, 1) == -1);
        check("Binary iterative: empty array", Searches.binarySearchIterative(empty, 1) == -1);
        check("Binary recursive: empty array", Searches.binarySearchRecursive(empty, 1) == -1);
        Integer[] single = {5};
        check("Binary iterative: one element found", Searches.binarySearchIterative(single, 5) == 0);
        check("Binary recursive: one element found", Searches.binarySearchRecursive(single, 5) == 0);
        check("Binary iterative: one element missing", Searches.binarySearchIterative(single, 6) == -1);

        // BOUNDARY: duplicates -> leftmost index, same for all three
        Integer[] dups = {1, 2, 2, 2, 3};
        check("Sequential: duplicates return leftmost", Searches.sequentialSearch(dups, 2) == 1);
        check("Binary iterative: duplicates return leftmost", Searches.binarySearchIterative(dups, 2) == 1);
        check("Binary recursive: duplicates return leftmost", Searches.binarySearchRecursive(dups, 2) == 1);

        // NORMAL: both binary versions agree with sequential on every key
        boolean allAgree = true;
        for (int key = -1; key <= 13; key++) {
            int s = Searches.sequentialSearch(sorted, key);
            if (s != Searches.binarySearchIterative(sorted, key)
                    || s != Searches.binarySearchRecursive(sorted, key)) {
                allAgree = false;
            }
        }
        check("All three searches agree on keys -1..13", allAgree);

        //NORMAL: custom Comparator (search Strings by length)
        String[] byLength = {"fig", "pear", "apple", "banana"};
        Comparator<String> len = Comparator.comparingInt(String::length);
        check("Binary iterative: Comparator by length",
                Searches.binarySearchIterative(byLength, "xxxxx", len) == 2);

        //isSorted helper: use it to guard binary search
        check("isSorted: true for sorted data", Searches.isSorted(sorted));
        check("isSorted: false for unsorted data", !Searches.isSorted(new Integer[]{3, 1, 2}));
        check("isSorted: true for empty array", Searches.isSorted(empty));
    }

    private static void testSearchInvalid() {
        Integer[] data = {1, 2, 3};
        check("Sequential: null array throws",
                throwsIllegalArgument(() -> Searches.sequentialSearch((Integer[]) null, 1)));
        check("Binary iterative: null array throws",
                throwsIllegalArgument(() -> Searches.binarySearchIterative((Integer[]) null, 1)));
        check("Binary recursive: null array throws",
                throwsIllegalArgument(() -> Searches.binarySearchRecursive((Integer[]) null, 1)));
        check("Sequential: null key throws",
                throwsIllegalArgument(() -> Searches.sequentialSearch(data, (Integer) null)));
        check("Binary iterative: null key throws",
                throwsIllegalArgument(() -> Searches.binarySearchIterative(data, (Integer) null)));
        check("Binary recursive: null comparator throws",
                throwsIllegalArgument(() -> Searches.binarySearchRecursive(data, 1, null)));
        check("isSorted: null array throws",
                throwsIllegalArgument(() -> Searches.isSorted((Integer[]) null)));
    }

    // Tiny test helpers
    private interface Action {
        void run();
    }

    private static boolean throwsIllegalArgument(Action action) {
        try {
            action.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }
}
