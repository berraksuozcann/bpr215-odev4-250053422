
import java.util.Arrays;
import java.util.NoSuchElementException;

@SuppressWarnings("unchecked")
public class MinHeap<T extends Comparable<T>> {

    private Object[] elements;
    private int size;

    public MinHeap() {
        elements = new Object[4];
        size = 0;
    }

    public void insert(T item) {

        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }

        elements[size] = item;
        int currentIndex = size;
        size++;

        while (currentIndex > 0) {

            int parentIndex = (currentIndex - 1) / 2;

            T current = (T) elements[currentIndex];
            T parent = (T) elements[parentIndex];

            if (current.compareTo(parent) < 0) {
                elements[currentIndex] = parent;
                elements[parentIndex] = current;
                currentIndex = parentIndex;
            } else {
                break;
            }
        }
    }

    public T removeMin() {

        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }

        T minimum = (T) elements[0];

        elements[0] = elements[size - 1];
        elements[size - 1] = null;
        size--;

        int currentIndex = 0;

        while (true) {

            int leftChildIndex = 2 * currentIndex + 1;
            int rightChildIndex = 2 * currentIndex + 2;
            int smallestIndex = currentIndex;

            if (leftChildIndex < size) {

                T leftChild = (T) elements[leftChildIndex];
                T smallest = (T) elements[smallestIndex];

                if (leftChild.compareTo(smallest) < 0) {
                    smallestIndex = leftChildIndex;
                }
            }

            if (rightChildIndex < size) {

                T rightChild = (T) elements[rightChildIndex];
                T smallest = (T) elements[smallestIndex];

                if (rightChild.compareTo(smallest) < 0) {
                    smallestIndex = rightChildIndex;
                }
            }

            if (smallestIndex == currentIndex) {
                break;
            }

            Object temporary = elements[currentIndex];
            elements[currentIndex] = elements[smallestIndex];
            elements[smallestIndex] = temporary;

            currentIndex = smallestIndex;
        }

        return minimum;
    }

    public T peek() {

        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }

        return (T) elements[0];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}

