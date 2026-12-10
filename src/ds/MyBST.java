
package ds;

import java.util.ArrayList;
import java.util.Comparator;

public class MyBST<T> {

    // Internal node specifically for the Binary Search Tree.
    private static class TreeNode<E> {
        E data;
        TreeNode<E> left;
        TreeNode<E> right;

        TreeNode(E data) {
            this.data = data;
        }
    }

    private TreeNode<T> root;
    private int size;

    private final Comparator<? super T> comparator;

    // Constructor
    public MyBST(Comparator<? super T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException(
                "Comparator cannot be null."
            );
        }

        this.comparator = comparator;
    }

    // Inserts an item. Returns false if it already exists.
    public boolean insert(T item) {
        if (item == null) {
            throw new IllegalArgumentException(
                "Null items are not allowed."
            );
        }

        boolean[] inserted = {false};

        root = insertRecursive(root, item, inserted);

        if (inserted[0]) {
            size++;
        }

        return inserted[0];
    }

    private TreeNode<T> insertRecursive(
            TreeNode<T> node,
            T item,
            boolean[] inserted) {

        if (node == null) {
            inserted[0] = true;
            return new TreeNode<>(item);
        }

        int comparison = comparator.compare(item, node.data);

        if (comparison < 0) {
            node.left = insertRecursive(
                node.left, item, inserted
            );
        } else if (comparison > 0) {
            node.right = insertRecursive(
                node.right, item, inserted
            );
        }

        return node;
    }

    // Searches for an item.
    public boolean search(T item) {
        if (item == null) {
            throw new IllegalArgumentException(
                "Null items are not allowed."
            );
        }

        TreeNode<T> current = root;

        while (current != null) {
            int comparison = comparator.compare(
                item, current.data
            );

            if (comparison == 0) {
                return true;
            } else if (comparison < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return false;
    }

    // Deletes an item. Returns false if it does not exist.
    public boolean delete(T item) {
        if (item == null) {
            throw new IllegalArgumentException(
                "Null items are not allowed."
            );
        }

        boolean[] deleted = {false};

        root = deleteRecursive(root, item, deleted);

        if (deleted[0]) {
            size--;
        }

        return deleted[0];
    }

    private TreeNode<T> deleteRecursive(
            TreeNode<T> node,
            T item,
            boolean[] deleted) {

        if (node == null) {
            return null;
        }

        int comparison = comparator.compare(item, node.data);

        if (comparison < 0) {
            node.left = deleteRecursive(
                node.left, item, deleted
            );
        } else if (comparison > 0) {
            node.right = deleteRecursive(
                node.right, item, deleted
            );
        } else {

            deleted[0] = true;

            // Case 1: No left child
            if (node.left == null) {
                return node.right;
            }

            // Case 2: No right child
            if (node.right == null) {
                return node.left;
            }

            // Case 3: Two children
            // Replace with the smallest value in the right subtree.
            TreeNode<T> successor = findMinimum(node.right);

            node.data = successor.data;
            node.right = removeMinimum(node.right);
        }

        return node;
    }

    // Finds the smallest node in a subtree.
    private TreeNode<T> findMinimum(TreeNode<T> node) {
        while (node.left != null) {
            node = node.left;
        }

        return node;
    }

    // Removes the smallest node from a subtree.
    private TreeNode<T> removeMinimum(TreeNode<T> node) {
        if (node.left == null) {
            return node.right;
        }

        node.left = removeMinimum(node.left);

        return node;
    }

    // Returns items in ascending comparator order.
    public ArrayList<T> inOrderTraversal() {
        ArrayList<T> result = new ArrayList<>();

        inOrderRecursive(root, result);

        return result;
    }

    private void inOrderRecursive(
            TreeNode<T> node,
            ArrayList<T> result) {

        if (node == null) {
            return;
        }

        inOrderRecursive(node.left, result);
        result.add(node.data);
        inOrderRecursive(node.right, result);
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    // Removes all items from the tree.
    public void clear() {
        root = null;
        size = 0;
    }
}
