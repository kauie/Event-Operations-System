package ds;

public class MyStack<T> {

    private Object[] data = new Object[4];
    private int size;            // number of items; also the index where the next item goes

    /** Puts an item on top. O(1) on average. */
    public void push(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Null items are not allowed.");
        }
        if (size == data.length) {
            grow();
        }
        data[size] = item;
        size++;
    }

    /** Removes and returns the top item. O(1). */
    @SuppressWarnings("unchecked")
    public T pop() {
        if (size == 0) {
            throw new IllegalStateException("Cannot pop: the stack is empty.");
        }
        size--;
        T item = (T) data[size];
        data[size] = null;       // let Java free the memory
        return item;
    }

    /** Returns the top item without removing it. O(1). */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (size == 0) {
            throw new IllegalStateException("Cannot peek: the stack is empty.");
        }
        return (T) data[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        data = new Object[4];
        size = 0;
    }

    private void grow() {
        Object[] bigger = new Object[data.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = data[i];
        }
        data = bigger;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[top] ");
        for (int i = size - 1; i >= 0; i--) {
            sb.append(data[i]);
            if (i > 0) {
                sb.append(" | ");
            }
        }
        return sb.toString();
    }
}