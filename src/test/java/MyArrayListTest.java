import com.example.listImplementations.MyArrayList;
import org.junit.jupiter.api.Test;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class MyArrayListTest {

    @Test
    void shouldBeEmptyWhenCreated() {
        MyArrayList<Integer> list = new MyArrayList<>();
        assertTrue(list.isEmpty());
    }

    @Test
    void shouldHaveZeroSizeWhenCreated() {
        MyArrayList<Integer> list = new MyArrayList<>();
        assertEquals(0, list.size());
    }

    @Test
    void shouldHaveZeroSizeForStringList() {
        MyArrayList<String> list = new MyArrayList<>();

        assertEquals(0, list.size());
    }
    @Test
    void shouldAddElement() {
        MyArrayList<Integer> list = new MyArrayList<>();

        assertTrue(list.add(10));
        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
        assertEquals(10, list.get(0));
    }

    @Test
    void shouldAddMultipleElements() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void shouldThrowExceptionForInvalidIndex() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(-1));

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(1));
    }

    @Test
    void shouldAllowNullElements() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(null);

        assertEquals(1, list.size());
        assertNull(list.get(0));
    }
    @Test
    void shouldResizeWhenArrayIsFull() {
        MyArrayList<Integer> list = new MyArrayList<>();

        for (int i = 0; i < 20; i++) {
            list.add(i);
        }

        assertEquals(20, list.size());

        for (int i = 0; i < 20; i++) {
            assertEquals(i, list.get(i));
        }
    }
    @Test
    void shouldReplaceElement() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(20, list.set(1, 50));
        assertEquals(50, list.get(1));
        assertEquals(3, list.size());
    }

    @Test
    void shouldThrowExceptionWhenSetIndexIsInvalid() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.set(-1, 50));

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.set(1, 50));
    }

    @Test
    void shouldAllowSettingNull() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);

        assertEquals(10, list.set(0, null));
        assertNull(list.get(0));
    }
    @Test
    void shouldInsertElementInMiddle() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        list.add(1, 50);

        assertEquals(4, list.size());
        assertEquals(10, list.get(0));
        assertEquals(50, list.get(1));
        assertEquals(20, list.get(2));
        assertEquals(30, list.get(3));
    }

    @Test
    void shouldInsertElementAtBeginning() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        list.add(0, 50);

        assertEquals(50, list.get(0));
        assertEquals(10, list.get(1));
        assertEquals(20, list.get(2));
        assertEquals(3, list.size());
    }

    @Test
    void shouldInsertElementAtEnd() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        list.add(2, 50);

        assertEquals(50, list.get(2));
        assertEquals(3, list.size());
    }

    @Test
    void shouldThrowExceptionForInvalidInsertionIndex() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.add(-1, 50));

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.add(2, 50));
    }

    @Test
    void shouldResizeWhenInsertingIntoFullList() {
        MyArrayList<Integer> list = new MyArrayList<>();

        for (int i = 0; i < 16; i++) {
            list.add(i);
        }

        list.add(0, 100);

        assertEquals(17, list.size());
        assertEquals(100, list.get(0));
        assertEquals(0, list.get(1));
        assertEquals(15, list.get(16));
    }
    @Test
    void shouldRemoveElementFromMiddle() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(20, list.remove(1));
        assertEquals(2, list.size());
        assertEquals(10, list.get(0));
        assertEquals(30, list.get(1));
    }

    @Test
    void shouldRemoveFirstElement() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        assertEquals(10, list.remove(0));
        assertEquals(20, list.get(0));
        assertEquals(1, list.size());
    }

    @Test
    void shouldRemoveLastElement() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        assertEquals(20, list.remove(1));
        assertEquals(1, list.size());
    }

    @Test
    void shouldBeEmptyAfterRemovingOnlyElement() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.remove(0);

        assertTrue(list.isEmpty());
    }

    @Test
    void shouldThrowExceptionForInvalidRemovalIndex() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(-1));

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(1));
    }
    @Test
    void shouldFindElementIndex() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(1, list.indexOf(20));
    }

    @Test
    void shouldReturnFirstOccurrence() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(20);

        assertEquals(1, list.indexOf(20));
    }

    @Test
    void shouldReturnMinusOneWhenElementNotFound() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);

        assertEquals(-1, list.indexOf(50));
    }

    @Test
    void shouldFindNullElement() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(null);

        assertEquals(1, list.indexOf(null));
        assertTrue(list.contains(null));
    }

    @Test
    void shouldCheckIfElementExists() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);

        assertTrue(list.contains(10));
        assertFalse(list.contains(50));
    }
    @Test
    void shouldRemoveElementByValue() {
        MyArrayList<String> list = new MyArrayList<>();

        list.add("Java");
        list.add("Python");
        list.add("Kotlin");

        assertTrue(list.remove("Python"));
        assertEquals(2, list.size());
        assertEquals("Kotlin", list.get(1));
    }

    @Test
    void shouldReturnFalseWhenElementNotFound() {
        MyArrayList<String> list = new MyArrayList<>();

        list.add("Java");

        assertFalse(list.remove("Python"));
        assertEquals(1, list.size());
    }

    @Test
    void shouldRemoveOnlyFirstOccurrence() {
        MyArrayList<String> list = new MyArrayList<>();

        list.add("Java");
        list.add("Python");
        list.add("Java");

        assertTrue(list.remove("Java"));
        assertEquals(2, list.size());
        assertEquals("Python", list.get(0));
        assertEquals("Java", list.get(1));
    }

    @Test
    void shouldRemoveNullElement() {
        MyArrayList<String> list = new MyArrayList<>();

        list.add(null);
        list.add("Java");

        assertTrue(list.remove(null));
        assertEquals(1, list.size());
        assertEquals("Java", list.get(0));
    }
    @Test
    void shouldFindLastOccurrence() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);

        assertEquals(3, list.lastIndexOf(20));
    }

    @Test
    void shouldReturnMinusOneWhenNotFound() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);

        assertEquals(-1, list.lastIndexOf(50));
    }

    @Test
    void shouldFindLastNullElement() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(null);
        list.add(10);
        list.add(null);

        assertEquals(2, list.lastIndexOf(null));
    }

    @Test
    void shouldReturnMinusOneForEmptyList() {
        MyArrayList<Integer> list = new MyArrayList<>();

        assertEquals(-1, list.lastIndexOf(10));
    }
    @Test
    void shouldClearList() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        list.clear();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
        assertFalse(list.contains(10));
    }

    @Test
    void shouldAllowAddingElementsAfterClear() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        list.clear();
        list.add(50);

        assertEquals(1, list.size());
        assertEquals(50, list.get(0));
    }

    @Test
    void shouldClearEmptyList() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.clear();

        assertTrue(list.isEmpty());
    }
    @Test
    void shouldIterateOverElements() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        Iterator<Integer> iterator = list.iterator();

        assertTrue(iterator.hasNext());
        assertEquals(10, iterator.next());
        assertEquals(20, iterator.next());
        assertEquals(30, iterator.next());
        assertFalse(iterator.hasNext());
    }

    @Test
    void shouldReturnFalseForEmptyList() {
        MyArrayList<Integer> list = new MyArrayList<>();

        assertFalse(list.iterator().hasNext());
    }

    @Test
    void shouldThrowExceptionWhenNoElementsRemain() {
        MyArrayList<Integer> list = new MyArrayList<>();

        Iterator<Integer> iterator = list.iterator();

        assertThrows(NoSuchElementException.class,
                () -> iterator.next());
    }

    @Test
    void shouldSupportEnhancedForLoop() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        int sum = 0;

        for (Integer number : list) {
            sum += number;
        }

        assertEquals(60, sum);
    }
    @Test
    void shouldDetectStructuralModification() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        Iterator<Integer> iterator = list.iterator();

        list.add(30);

        assertThrows(ConcurrentModificationException.class,
                () -> iterator.next());
    }
    @Test
    void shouldDetectModificationAfterAdding() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        Iterator<Integer> iterator = list.iterator();

        list.add(30);

        assertThrows(ConcurrentModificationException.class,
                () -> iterator.next());
    }

    @Test
    void shouldDetectModificationAfterRemoving() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        Iterator<Integer> iterator = list.iterator();

        list.remove(0);

        assertThrows(ConcurrentModificationException.class,
                () -> iterator.next());
    }

    @Test
    void shouldDetectModificationAfterClear() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);

        Iterator<Integer> iterator = list.iterator();

        list.clear();

        assertThrows(ConcurrentModificationException.class,
                () -> iterator.next());
    }

    @Test
    void shouldAllowSetWithoutInvalidatingIterator() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        Iterator<Integer> iterator = list.iterator();

        list.set(0, 50);

        assertEquals(50, iterator.next());
    }
    @Test
    void shouldRemoveElementUsingIterator() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        Iterator<Integer> iterator = list.iterator();

        iterator.next();
        iterator.next();
        iterator.remove();

        assertEquals(2, list.size());
        assertEquals(10, list.get(0));
        assertEquals(30, list.get(1));

        assertEquals(30, iterator.next());
    }
    @Test
    void shouldThrowExceptionWhenRemoveCalledBeforeNext() {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(10);

        Iterator<Integer> iterator = list.iterator();

        assertThrows(IllegalStateException.class,
                () -> iterator.remove());
    }
    @Test
    void shouldNotAllowRemovingTwice() {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);

        Iterator<Integer> iterator = list.iterator();

        iterator.next();
        iterator.remove();

        assertThrows(IllegalStateException.class,
                () -> iterator.remove());
    }
}