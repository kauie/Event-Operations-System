
package ds;

public class MyStackTest {

    public static void main(String[] args) {

        MyStack<Integer> stack = new MyStack<>();

        // TEST 1: Initial state
        check(stack.isEmpty(), "Initially empty");
        check(stack.size() == 0, "Initial size");

        // TEST 2: Push items
        stack.push(10);
        stack.push(20);
        stack.push(30);

        check(stack.size() == 3, "Push and size");
        check(!stack.isEmpty(), "Not empty after pushing");

        // TEST 3: Peek
        check(stack.peek() == 30, "Peek top item");
        check(stack.size() == 3, "Peek does not remove item");

        // TEST 4: Pop (LIFO)
        check(stack.pop() == 30, "Pop first item");
        check(stack.pop() == 20, "Pop second item");
        check(stack.pop() == 10, "Pop third item");

        check(stack.isEmpty(), "Empty after popping all items");

        // TEST 5: Automatic array growth
        for (int i = 1; i <= 10; i++) {
            stack.push(i);
        }

        check(stack.size() == 10, "Automatic array growth");

        boolean correctOrder = true;

        for (int i = 10; i >= 1; i--) {
            if (stack.pop() != i) {
                correctOrder = false;
                break;
            }
        }

        check(correctOrder, "Correct order after array growth");
        check(stack.isEmpty(), "Empty after growth test");

        // TEST 6: Clear
        stack.push(100);
        stack.push(200);
        stack.clear();

        check(stack.isEmpty(), "Clear");
        check(stack.size() == 0, "Size after clear");

        // TEST 7: Push after clearing
        stack.push(500);

        check(stack.peek() == 500, "Push after clear");

        // TEST 8: Empty stack exceptions
        stack.clear();

        expectException(
            IllegalStateException.class,
            () -> stack.pop(),
            "Pop empty stack"
        );

        expectException(
            IllegalStateException.class,
            () -> stack.peek(),
            "Peek empty stack"
        );

        // TEST 9: Reject null
        expectException(
            IllegalArgumentException.class,
            () -> stack.push(null),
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