
package ds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyQueueTest {

    public static void main(String[] args) {

        MyQueue<Integer> queue = new MyQueue<>();

        // TEST 1: Initial state
        check(queue.isEmpty(), "Initially empty");
        check(queue.size() == 0, "Initial size");

        // TEST 2: Enqueue items
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        check(queue.size() == 3, "Enqueue and size");
        check(!queue.isEmpty(), "Not empty after enqueue");

        // TEST 3: Peek
        check(queue.peek() == 10, "Peek front item");
        check(queue.size() == 3, "Peek does not remove item");

        // TEST 4: FIFO order
        check(queue.dequeue() == 10, "Dequeue first item");
        check(queue.dequeue() == 20, "Dequeue second item");
        check(queue.dequeue() == 30, "Dequeue third item");

        check(queue.isEmpty(), "Empty after dequeuing all");

        // TEST 5: Reuse after becoming empty
        queue.enqueue(40);

        check(queue.peek() == 40, "Enqueue after becoming empty");
        check(queue.dequeue() == 40, "Dequeue after becoming empty");
        check(queue.isEmpty(), "Empty again");

        // TEST 6: Iterator
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        ArrayList<Integer> items = new ArrayList<>();

        for (int item : queue) {
            items.add(item);
        }

        check(
            items.equals(Arrays.asList(1, 2, 3)),
            "For-each iteration order"
        );

        // TEST 7: Iterator next()
        Iterator<Integer> iterator = queue.iterator();

        check(iterator.next() == 1, "Iterator first item");
        check(iterator.next() == 2, "Iterator second item");
        check(iterator.next() == 3, "Iterator third item");

        expectException(
            NoSuchElementException.class,
            () -> iterator.next(),
            "Iterator beyond last item"
        );

        // TEST 8: toString()
        check(
            queue.toString().equals("[front] 1 -> 2 -> 3"),
            "Display queue"
        );

        // TEST 9: Clear
        queue.clear();

        check(queue.isEmpty(), "Clear");
        check(queue.size() == 0, "Size after clear");

        // TEST 10: Enqueue after clearing
        queue.enqueue(100);

        check(queue.peek() == 100, "Enqueue after clear");

        // TEST 11: Empty queue exceptions
        queue.clear();

        expectException(
            IllegalStateException.class,
            () -> queue.dequeue(),
            "Dequeue empty queue"
        );

        expectException(
            IllegalStateException.class,
            () -> queue.peek(),
            "Peek empty queue"
        );

        // TEST 12: Reject null
        expectException(
            IllegalArgumentException.class,
            () -> queue.enqueue(null),
            "Reject null item"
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