
package ds;

import java.util.Arrays;

public class MyLinkedListTest {

    public static void main(String[] args) {

        MyLinkedList<Integer> list = new MyLinkedList<>();

        // TEST 1: Add items
        list.add(10);
        list.add(20);
        list.add(30);

        check(list.size() == 3, "Add and size");
        check(list.toString().equals("[10 -> 20 -> 30]"),
                "Display list");

        // TEST 2: Add at specific positions
        list.add(0, 5);
        list.add(2, 15);
        list.add(list.size(), 40);

        check(
            list.traverse().equals(Arrays.asList(5, 10, 15, 20, 30, 40)),
            "Add at specific positions"
        );

        // TEST 3: Get items
        check(list.get(0) == 5, "Get first item");
        check(list.get(2) == 15, "Get middle item");
        check(list.get(5) == 40, "Get last item");

        // TEST 4: Search items
        check(list.indexOf(20) == 3, "Index of existing item");
        check(list.indexOf(99) == -1, "Index of missing item");
        check(list.contains(30), "Contains existing item");
        check(!list.contains(99), "Does not contain missing item");

        // TEST 5: Remove items
        check(list.remove(0) == 5, "Remove first item");
        check(list.remove(2) == 20, "Remove middle item");
        check(list.remove(list.size() - 1) == 40, "Remove last item");

        check(
            list.traverse().equals(Arrays.asList(10, 15, 30)),
            "List after removals"
        );

        // TEST 6: Check iterator
        int sum = 0;

        for (int item : list) {
            sum += item;
        }

        check(sum == 55, "Iterator");

        // TEST 7: Clear the list
        list.clear();

        check(list.isEmpty(), "Clear");
        check(list.size() == 0, "Size after clear");
        check(list.traverse().isEmpty(), "Traversal after clear");

        // TEST 8: Add again after clearing
        list.add(100);

        check(list.get(0) == 100, "Add after clear");

        // TEST 9: Invalid indexes
        expectException(
            IndexOutOfBoundsException.class,
            () -> list.get(-1),
            "Negative index"
        );

        expectException(
            IndexOutOfBoundsException.class,
            () -> list.get(1),
            "Index outside list"
        );

        expectException(
            IndexOutOfBoundsException.class,
            () -> list.add(3, 200),
            "Invalid insertion index"
        );

        expectException(
            IndexOutOfBoundsException.class,
            () -> list.remove(1),
            "Invalid removal index"
        );

        // TEST 10: Null items
        expectException(
            IllegalArgumentException.class,
            () -> list.add(null),
            "Reject null item"
        );

        expectException(
            IllegalArgumentException.class,
            () -> list.add(0, null),
            "Reject null at specific position"
        );

        System.out.println("\nAll tests passed!");
    }

    private static void check(boolean condition, String testName) {

        if (condition) {
            System.out.println("[PASSED] " + testName);
        } else {
            throw new AssertionError("[FAILED] " + testName);
        }
    }

    private static void expectException(
        Class<? extends Throwable> expected,
        Runnable action,
        String testName
    ) {
        try {
            action.run();
        } catch (Throwable error) {
            if (expected.isInstance(error)) {
                System.out.println("[PASSED] " + testName);
                return;
            }

            throw new AssertionError(
                "[FAILED] " + testName +
                " - Unexpected exception: " + error
            );
        }

        throw new AssertionError(
            "[FAILED] " + testName +
            " - Expected exception was not thrown."
        );
    }
}
