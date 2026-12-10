
package ds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

public class MyLinkedList<T> implements Iterable<T> {

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // Adds an item at the end.
    public void add(T item) {
        requireNonNull(item);

        Node<T> node = new Node<>(item);

        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }

        size++;
    }

    // Adds an item at a specific position.
    public void add(int index, T item) {
        requireNonNull(item);

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(
                "Index: " + index + ", Size: " + size
            );
        }

        if (index == size) {
            add(item);
            return;
        }

        Node<T> node = new Node<>(item);

        if (index == 0) {
            node.next = head;
            head = node;
        } else {
            Node<T> before = nodeAt(index - 1);

            node.next = before.next;
            before.next = node;
        }

        size++;
    }

    // Returns an item at a specific position.
    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).data;
    }

    // Removes an item and returns its value.
    public T remove(int index) {
        checkIndex(index);

        T removed;

        if (index == 0) {
            removed = head.data;
            head = head.next;

            if (head == null) {
                tail = null;
            }

        } else {
            Node<T> before = nodeAt(index - 1);
            Node<T> target = before.next;

            removed = target.data;
            before.next = target.next;

            if (target == tail) {
                tail = before;
            }
        }

        size--;
        return removed;
    }

    // Finds the position of an item.
    public int indexOf(T item) {
        int index = 0;

        for (Node<T> current = head;
             current != null;
             current = current.next) {

            if (Objects.equals(current.data, item)) {
                return index;
            }

            index++;
        }

        return -1;
    }

    // Checks whether an item exists.
    public boolean contains(T item) {
        return indexOf(item) != -1;
    }

    // Returns the number of items.
    public int size() {
        return size;
    }

    // Checks whether the list is empty.
    public boolean isEmpty() {
        return size == 0;
    }

    // Removes all items.
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    // Returns all items in order.
    public ArrayList<T> traverse() {
        ArrayList<T> items = new ArrayList<>();

        for (Node<T> current = head;
             current != null;
             current = current.next) {

            items.add(current.data);
        }

        return items;
    }

    // Finds a node at a specific position.
    private Node<T> nodeAt(int index) {
        Node<T> current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current;
    }

    // Checks whether an index is valid.
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                "Index: " + index + ", Size: " + size
            );
        }
    }

    // Prevents null items.
    private void requireNonNull(T item) {
        if (item == null) {
            throw new IllegalArgumentException(
                "Null items are not allowed."
            );
        }
    }

    @Override
    public Iterator<T> iterator() {
        return traverse().iterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");

        for (Node<T> current = head;
             current != null;
             current = current.next) {

            sb.append(current.data);

            if (current.next != null) {
                sb.append(" -> ");
            }
        }

        return sb.append("]").toString();
    }
}
