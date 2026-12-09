
package ds;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyQueue<T> implements Iterable<T> {

    private Node<T> front;
    private Node<T> rear;
    private int size;

    public MyQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    // Adds an item at the back of the Queue.
    public void enqueue(T item) {

        if (item == null) {
            throw new IllegalArgumentException(
                "Null items are not allowed."
            );
        }

        Node<T> node = new Node<>(item);

        if (rear == null) {
            front = node;
            rear = node;
        } else {
            rear.next = node;
            rear = node;
        }

        size++;
    }

    // Removes and returns the front item.
    public T dequeue() {

        if (front == null) {
            throw new IllegalStateException(
                "Cannot dequeue: the queue is empty."
            );
        }

        T item = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;

        return item;
    }

    // Returns the front item without removing it.
    public T peek() {

        if (front == null) {
            throw new IllegalStateException(
                "Cannot peek: the queue is empty."
            );
        }

        return front.data;
    }

    // Checks whether the Queue is empty.
    public boolean isEmpty() {
        return size == 0;
    }

    // Returns the number of items.
    public int size() {
        return size;
    }

    // Removes all items.
    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    // Allows the Queue to be used in a for-each loop.
    @Override
    public Iterator<T> iterator() {

        return new Iterator<T>() {

            private Node<T> current = front;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {

                if (!hasNext()) {
                    throw new NoSuchElementException(
                        "No more items in the Queue."
                    );
                }

                T item = current.data;
                current = current.next;

                return item;
            }
        };
    }

    // Displays Queue contents from front to rear.
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder("[front] ");

        for (Node<T> current = front;
             current != null;
             current = current.next) {

            sb.append(current.data);

            if (current.next != null) {
                sb.append(" -> ");
            }
        }

        return sb.toString();
    }
}