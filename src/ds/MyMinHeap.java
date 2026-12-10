package ds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class MyMinHeap<T> {

    private Object[] data = new Object[8];
    private int size;

    private final Comparator<? super T> comparator;

    public MyMinHeap(Comparator<? super T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException(
                "Comparator cannot be null."
            );
        }

        this.comparator = comparator;
    }

    // Inserts an item into the heap and maintains the min-heap property.
    public void insert(T item) {
        if (item == null) {
            throw new IllegalArgumentException(
                "Null items are not allowed."
            );
        }

        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }

        data[size] = item;
        bubbleUp(size);
        size++;
    }

    // Removes and returns the item with the smallest comparator value.
    @SuppressWarnings("unchecked")
    public T extractMin() {
        if (isEmpty()) {
            throw new IllegalStateException(
                "Cannot extract: the heap is empty."
            );
        }

        T top = (T) data[0];

        size--;

        if (size > 0) {
            data[0] = data[size];
        }

        data[size] = null;

        if (size > 0) {
            sinkDown(0);
        }

        return top;
    }

    // Views the highest-priority item.
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException(
                "Cannot peek: the heap is empty."
            );
        }

        return (T) data[0];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        data = new Object[8];
        size = 0;
    }

    // Returns items in priority order without changing the heap.
    public ArrayList<T> toSortedList() {
        MyMinHeap<T> copy = new MyMinHeap<>(comparator);

        copy.data = Arrays.copyOf(data, data.length);
        copy.size = size;

        ArrayList<T> result = new ArrayList<>();

        while (!copy.isEmpty()) {
            result.add(copy.extractMin());
        }

        return result;
    }

    @SuppressWarnings("unchecked")
    private int compareAt(int i, int j) {
        return comparator.compare(
            (T) data[i],
            (T) data[j]
        );
    }

    private void swap(int i, int j) {
        Object temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }

    private void bubbleUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (compareAt(index, parent) < 0) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void sinkDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;

            int smallest = index;

            if (left < size &&
                compareAt(left, smallest) < 0) {
                smallest = left;
            }

            if (right < size &&
                compareAt(right, smallest) < 0) {
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            swap(index, smallest);
            index = smallest;
        }
    }
}
