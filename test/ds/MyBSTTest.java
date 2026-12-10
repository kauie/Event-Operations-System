
package ds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class MyBSTTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("[PASSED] " + testName);
            passed++;
        } else {
            System.out.println("[FAILED] " + testName);
            failed++;
        }
    }

    public static void expectException(
            String testName, Runnable action) {

        try {
            action.run();
            System.out.println("[FAILED] " + testName
                    + " - Exception was not thrown");
            failed++;
        } catch (IllegalArgumentException e) {
            System.out.println("[PASSED] " + testName);
            passed++;
        }
    }

    public static void main(String[] args) {

        System.out.println("===== BST TEST =====");

        // 1. Constructor and empty tree
        MyBST<Integer> tree =
                new MyBST<>(Comparator.naturalOrder());

        check("Create BST", tree != null);
        check("New BST is empty", tree.isEmpty());
        check("Initial size is zero", tree.size() == 0);

        // 2. Insert values
        check("Insert root", tree.insert(50));
        check("Insert smaller value", tree.insert(30));
        check("Insert larger value", tree.insert(70));
        check("Insert another smaller value", tree.insert(20));
        check("Insert another larger value", tree.insert(40));
        check("Insert left subtree value", tree.insert(60));
        check("Insert right subtree value", tree.insert(80));
        check("Insert node with one child later", tree.insert(65));

        check("Size after insertion", tree.size() == 8);
        check("BST is not empty", !tree.isEmpty());

        // 3. Duplicate insertion
        check("Reject duplicate value", !tree.insert(40));
        check("Size unchanged after duplicate",
                tree.size() == 8);

        // 4. Search
        check("Find existing root", tree.search(50));
        check("Find existing value", tree.search(40));
        check("Find another existing value", tree.search(80));
        check("Return false for missing value",
                !tree.search(100));

        // 5. In-order traversal
        ArrayList<Integer> expected = new ArrayList<>(
                Arrays.asList(20, 30, 40, 50, 60, 65, 70, 80)
        );

        check("In-order traversal is sorted",
                tree.inOrderTraversal().equals(expected));

        check("Traversal does not change tree size",
                tree.size() == 8);

        // 6. Delete a leaf node
        check("Delete leaf node", tree.delete(20));
        check("Leaf node no longer exists",
                !tree.search(20));
        check("Size after deleting leaf",
                tree.size() == 7);

        // 7. Delete a node with one child
        check("Delete node with one child", tree.delete(60));
        check("Deleted node no longer exists",
                !tree.search(60));
        check("Its child is preserved", tree.search(65));
        check("Size after one-child deletion",
                tree.size() == 6);

        // 8. Delete a node with two children
        check("Delete node with two children", tree.delete(70));
        check("Deleted node no longer exists",
                !tree.search(70));
        check("Successor is preserved", tree.search(80));
        check("Left child is preserved", tree.search(65));
        check("Size after two-child deletion",
                tree.size() == 5);

        // 9. Delete nonexistent value
        check("Return false for missing deletion",
                !tree.delete(999));
        check("Size unchanged after missing deletion",
                tree.size() == 5);

        // 10. Verify traversal after deletions
        ArrayList<Integer> afterDeletion = new ArrayList<>(
                Arrays.asList(30, 40, 50, 65, 80)
        );

        check("Traversal remains sorted after deletion",
                tree.inOrderTraversal().equals(afterDeletion));

        // 11. Clear
        tree.clear();

        check("Clear removes all items", tree.isEmpty());
        check("Size becomes zero after clear",
                tree.size() == 0);
        check("Traversal is empty after clear",
                tree.inOrderTraversal().isEmpty());

        // 12. Null input validation
        expectException("Reject null insertion",
                () -> tree.insert(null));

        expectException("Reject null search",
                () -> tree.search(null));

        expectException("Reject null deletion",
                () -> tree.delete(null));

        // 13. Null comparator validation
        expectException("Reject null comparator",
                () -> new MyBST<Integer>(null));

        // 14. Custom comparator
        MyBST<Integer> reverseTree =
                new MyBST<>(Comparator.reverseOrder());

        reverseTree.insert(10);
        reverseTree.insert(30);
        reverseTree.insert(20);

        ArrayList<Integer> reverseExpected =
                new ArrayList<>(
                    Arrays.asList(30, 20, 10)
                );

        check("Custom comparator controls ordering",
                reverseTree.inOrderTraversal()
                        .equals(reverseExpected));

        System.out.println("\n===== TEST SUMMARY =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));

        if (failed == 0) {
            System.out.println("\nALL TESTS PASSED!");
        } else {
            System.out.println("\nSOME TESTS FAILED!");
        }
    }
}
