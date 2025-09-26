package sk.foxer;

/**
 * A generic dynamic array implementation.
 * @param <T> Type of elements stored.
 */
public class DynamicArray<T> {
    private Object[] array;
    private int size;
    private int capacity;

    private static final int DEFAULT_CAPACITY = 10;
    private static final double GROWTH_FACTOR = 2.0;
    private static final double SHRINK_THRESHOLD = 0.5;

    // Constructors
    public DynamicArray() {
        this(DEFAULT_CAPACITY);
    }

    public DynamicArray(int initialCapacity) {
        array = new Object[initialCapacity];
        size = 0;
        capacity = initialCapacity;
    }

    // Core operations

    /** Adds an element to the end of the array. */
    public void add(T element) {
        ensureCapacityForAdd();
        array[size++] = element;
    }

    /** Inserts an element at a specified index. */
    public void add(int index, T element) {
        checkAddIndex(index);
        ensureCapacityForAdd();
        System.arraycopy(array, index, array, index + 1, size - index);
        array[index] = element;
        size++;
    }

    /** Retrieves the element at a specified index. */
    public T get(int index) {
        checkIndex(index);
        return (T) array[index];
    }

    /** Updates the element at a specified index. */
    public void set(int index, T element) {
        checkIndex(index);
        array[index] = element;
    }

    /** Removes the element at a specified index. */
    public T remove(int index) {
        checkIndex(index);
        T removed = (T) array[index];
        System.arraycopy(array, index + 1, array, index, size - index - 1);
        array[--size] = null;
        maybeShrink();
        return removed;
    }

    /** Removes the first occurrence of the specified element. */
    public boolean removeElement(T element) {
        int idx = indexOf(element);
        if (idx != -1) {
            remove(idx);
            return true;
        }
        return false;
    }

    /** Returns the index of the first occurrence of the element, or -1 if not found. */
    public int indexOf(T element) {
        for (int i = 0; i < size; i++) {
            if (array[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }

    /** Returns true if the array contains the specified element. */
    public boolean contains(T element) {
        return indexOf(element) != -1;
    }

    // Utility methods

    /** Returns true if the array is empty. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Clears the array. */
    public void clear() {
        array = new Object[DEFAULT_CAPACITY];
        size = 0;
        capacity = DEFAULT_CAPACITY;
    }

    /** Returns an array containing all elements. */
    public Object[] toArray() {
        Object[] result = new Object[size];
        System.arraycopy(array, 0, result, 0, size);
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    // Getters for testing
    public int getSize() { return size; }
    public int getCapacity() { return capacity; }
    public void setSize(int size) { this.size = size; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    // Private helpers

    private void ensureCapacityForAdd() {
        if (size == capacity) grow();
    }

    private void maybeShrink() {
        if (size < capacity * SHRINK_THRESHOLD && capacity > DEFAULT_CAPACITY) shrink();
    }

    private void grow() {
        int newCapacity = (int) (capacity * GROWTH_FACTOR);
        Object[] newArray = new Object[newCapacity];
        System.arraycopy(array, 0, newArray, 0, size);
        array = newArray;
        capacity = newCapacity;
    }

    private void shrink() {
        int newCapacity = Math.max(DEFAULT_CAPACITY, (int) (capacity / GROWTH_FACTOR));
        Object[] newArray = new Object[newCapacity];
        System.arraycopy(array, 0, newArray, 0, size);
        array = newArray;
        capacity = newCapacity;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }

    private void checkAddIndex(int index) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }
}
