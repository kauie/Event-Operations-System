
package ds;

import java.util.ArrayList;
import java.util.Comparator;

public class MyMinHeapTest {

    public static void main(String[] args) {

        MyMinHeap<Integer> heap =
            new MyMinHeap<>(Comparator.naturalOrder());

        // TEST 1: Insert items
        heap.insert(5);
        heap.insert(3);
        heap.insert(8);
        heap.insert(1);
        heap.insert(4);

        check(heap.size() == 5, "Insert and size");

        // TEST 2: Check the smallest item
        check(heap.peek() == 1, "Peek");

        // TEST 3: Check sorted list
        ArrayList<Integer> sorted = heap.toSortedList();

        check(
            sorted.equals(
                new ArrayList<>(java.util.Arrays.asList(1, 3, 4, 5, 8))
            ),
            "Sorted list"
        );

        // Make sure the original heap was not changed
        check(heap.size() == 5, "Original heap preserved");
        check(heap.peek() == 1, "Original heap still valid");

        // TEST 4: Extract items in order
        check(heap.extractMin() == 1, "Extract first");
        check(heap.extractMin() == 3, "Extract second");
        check(heap.extractMin() == 4, "Extract third");
        check(heap.extractMin() == 5, "Extract fourth");
        check(heap.extractMin() == 8, "Extract fifth");

        check(heap.isEmpty(), "Heap becomes empty");

        // TEST 5: Clear the heap
        heap.insert(10);
        heap.insert(20);
        heap.clear();

        check(heap.isEmpty(), "Clear");
        check(heap.size() == 0, "Size after clear");

        System.out.println("\nAll tests passed!");
    }

    private static void check(boolean condition, String testName) {

        if (condition) {
            System.out.println("[PASSED] " + testName);
        } else {
            throw new AssertionError(
                "[FAILED] " + testName
            );
        }
    }
}
