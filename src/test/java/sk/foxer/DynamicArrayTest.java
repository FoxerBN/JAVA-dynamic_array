package sk.foxer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DynamicArrayTest {

    private DynamicArray<Integer> array;

    @BeforeEach
    void setUp() {
        array = new DynamicArray<>();
    }

    @Test
    void testConstructorDefault() {
        assertEquals(0, array.getSize());
        assertEquals(10, array.getCapacity());
    }

    @Test
    void testConstructorWithInitialCapacity() {
        DynamicArray<String> customArray = new DynamicArray<>(5);
        assertEquals(0, customArray.getSize());
        assertEquals(5, customArray.getCapacity());
    }

    @Test
    void testAdd() {
        array.add(1);
        array.add(2);

        assertEquals(2, array.getSize());
        assertEquals(1, array.get(0));
        assertEquals(2, array.get(1));
    }

    @Test
    void testAddGrowsCapacity() {
        // Fill array to capacity
        for (int i = 0; i < 10; i++) {
            array.add(i);
        }
        assertEquals(10, array.getCapacity());

        // Add one more to trigger growth
        array.add(10);
        assertEquals(20, array.getCapacity());
        assertEquals(11, array.getSize());
    }

    @Test
    void testAddAtIndex() {
        array.add(1);
        array.add(3);
        array.add(1, 2); // Insert 2 at index 1

        assertEquals(3, array.getSize());
        assertEquals(1, array.get(0));
        assertEquals(2, array.get(1));
        assertEquals(3, array.get(2));
    }

    @Test
    void testAddAtIndexBoundaries() {
        array.add(1);
        array.add(0, 0); // Insert at beginning
        array.add(2, 2); // Insert at end

        assertEquals(0, array.get(0));
        assertEquals(1, array.get(1));
        assertEquals(2, array.get(2));
    }

    @Test
    void testAddAtInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> array.add(-1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> array.add(1, 1));

        array.add(1);
        assertThrows(IndexOutOfBoundsException.class, () -> array.add(2, 2));
    }

    @Test
    void testGet() {
        array.add(10);
        array.add(20);

        assertEquals(10, array.get(0));
        assertEquals(20, array.get(1));
    }

    @Test
    void testGetInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(0));

        array.add(1);
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(1));
    }

    @Test
    void testSet() {
        array.add(1);
        array.add(2);

        array.set(0, 10);
        array.set(1, 20);

        assertEquals(10, array.get(0));
        assertEquals(20, array.get(1));
        assertEquals(2, array.getSize()); // Size unchanged
    }

    @Test
    void testSetInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> array.set(-1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> array.set(0, 1));

        array.add(1);
        assertThrows(IndexOutOfBoundsException.class, () -> array.set(1, 2));
    }

    @Test
    void testRemove() {
        array.add(1);
        array.add(2);
        array.add(3);

        Integer removed = array.remove(1);

        assertEquals(2, removed);
        assertEquals(2, array.getSize());
        assertEquals(1, array.get(0));
        assertEquals(3, array.get(1));
    }

    @Test
    void testRemoveLastElement() {
        array.add(1);
        array.add(2);

        Integer removed = array.remove(1);

        assertEquals(2, removed);
        assertEquals(1, array.getSize());
        assertEquals(1, array.get(0));
    }

    @Test
    void testRemoveFirstElement() {
        array.add(1);
        array.add(2);
        array.add(3);

        Integer removed = array.remove(0);

        assertEquals(1, removed);
        assertEquals(2, array.getSize());
        assertEquals(2, array.get(0));
        assertEquals(3, array.get(1));
    }

    @Test
    void testRemoveInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> array.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> array.remove(0));

        array.add(1);
        assertThrows(IndexOutOfBoundsException.class, () -> array.remove(1));
    }

    @Test
    void testRemoveShrinkCapacity() {
        // Fill to trigger growth
        for (int i = 0; i < 11; i++) {
            array.add(i);
        }
        assertEquals(20, array.getCapacity());

        // Remove enough elements to trigger shrink
        for (int i = 0; i < 6; i++) {
            array.remove(0);
        }

        // Should shrink when size < capacity * 0.5 and capacity > DEFAULT_CAPACITY
        assertEquals(10, array.getCapacity());
        assertEquals(5, array.getSize());
    }

    @Test
    void testRemoveElement() {
        array.add(1);
        array.add(2);
        array.add(3);

        assertTrue(array.removeElement(2));
        assertEquals(2, array.getSize());
        assertEquals(1, array.get(0));
        assertEquals(3, array.get(1));

        assertFalse(array.removeElement(5)); // Element not found
    }

    @Test
    void testRemoveElementFirst() {
        array.add(1);
        array.add(2);

        assertTrue(array.removeElement(1));
        assertEquals(1, array.getSize());
        assertEquals(2, array.get(0));
    }

    @Test
    void testToArray() {
        array.add(1);
        array.add(2);
        array.add(3);

        Object[] result = array.toArray();

        assertEquals(3, result.length);
        assertEquals(1, result[0]);
        assertEquals(2, result[1]);
        assertEquals(3, result[2]);
    }

    @Test
    void testToArrayEmpty() {
        Object[] result = array.toArray();
        assertEquals(0, result.length);
    }

    @Test
    void testGettersAndSetters() {
        assertEquals(0, array.getSize());
        assertEquals(10, array.getCapacity());

        array.setSize(5);
        array.setCapacity(15);

        assertEquals(5, array.getSize());
        assertEquals(15, array.getCapacity());
    }

    @Test
    void testContains() {
        array.add(1);
        array.add(2);
        assertTrue(array.contains(1));
        assertTrue(array.contains(2));
        assertFalse(array.contains(3));
    }

    @Test
    void testClear() {
        array.add(1);
        array.add(2);
        array.clear();
        assertEquals(0, array.getSize());
        assertEquals(10, array.getCapacity());
        assertTrue(array.isEmpty());
    }

    @Test
    void testIsEmpty() {
        assertTrue(array.isEmpty());
        array.add(1);
        assertFalse(array.isEmpty());
        array.remove(0);
        assertTrue(array.isEmpty());
    }

    @Test
    void testToString() {
        assertEquals("[]", array.toString());
        array.add(1);
        assertEquals("[1]", array.toString());
        array.add(2);
        array.add(3);
        assertEquals("[1, 2, 3]", array.toString());
    }
}