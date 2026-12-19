import com.example.setImplementations.MyHashSet;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class MyHashSetTest {

    @Test
    void shouldBeEmptyWhenCreated() {
        MyHashSet<Integer> set = new MyHashSet<>();

        assertTrue(set.isEmpty());
    }

    @Test
    void shouldHaveZeroSizeWhenCreated() {
        MyHashSet<Integer> set = new MyHashSet<>();

        assertEquals(0, set.size());
    }
    @Test
    void shouldAddElement() {
        MyHashSet<Integer> set = new MyHashSet<>();

        assertTrue(set.add(10));
        assertEquals(1, set.size());
        assertFalse(set.isEmpty());
    }

    @Test
    void shouldAddMultipleElements() {
        MyHashSet<Integer> set = new MyHashSet<>();

        assertTrue(set.add(10));
        assertTrue(set.add(20));
        assertTrue(set.add(30));

        assertEquals(3, set.size());
    }

    @Test
    void shouldNotAllowDuplicates() {
        MyHashSet<Integer> set = new MyHashSet<>();

        assertTrue(set.add(10));
        assertFalse(set.add(10));
        assertFalse(set.add(10));

        assertEquals(1, set.size());
    }

    @Test
    void shouldCompareElementsByValue() {
        MyHashSet<String> set = new MyHashSet<>();

        assertTrue(set.add(new String("Java")));
        assertFalse(set.add(new String("Java")));

        assertEquals(1, set.size());
    }

    @Test
    void shouldAllowOneNullElement() {
        MyHashSet<Integer> set = new MyHashSet<>();

        assertTrue(set.add(null));
        assertFalse(set.add(null));

        assertEquals(1, set.size());
    }
    @Test
    void shouldContainExistingElement() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);

        assertTrue(set.contains(10));
        assertFalse(set.contains(20));
    }

    @Test
    void shouldRemoveExistingElement() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);
        set.add(20);

        assertTrue(set.remove(10));
        assertFalse(set.contains(10));
        assertEquals(1, set.size());
    }

    @Test
    void shouldReturnFalseWhenRemovingMissingElement() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);

        assertFalse(set.remove(20));
        assertEquals(1, set.size());
    }

    @Test
    void shouldRemoveNullElement() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(null);

        assertTrue(set.contains(null));
        assertTrue(set.remove(null));
        assertFalse(set.contains(null));
        assertTrue(set.isEmpty());
    }
    @Test
    void shouldClearSet() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);

        set.clear();

        assertEquals(0, set.size());
        assertTrue(set.isEmpty());
        assertFalse(set.contains(10));
    }

    @Test
    void shouldAddElementAfterClear() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);
        set.clear();

        assertTrue(set.add(20));
        assertEquals(1, set.size());
        assertTrue(set.contains(20));
    }

    @Test
    void shouldClearEmptySet() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.clear();

        assertTrue(set.isEmpty());
    }
    @Test
    void shouldSupportEnhancedForLoop() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);

        int sum = 0;

        for (Integer number : set) {
            sum += number;
        }

        assertEquals(60, sum);
    }

    @Test
    void shouldIterateOverAllElements() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);

        Set<Integer> result = new HashSet<>();

        for (Integer number : set) {
            result.add(number);
        }

        assertEquals(Set.of(10, 20, 30), result);
    }

    @Test
    void shouldHaveNoNextWhenSetIsEmpty() {
        MyHashSet<Integer> set = new MyHashSet<>();

        assertFalse(set.iterator().hasNext());
    }
    @Test
    void shouldRemoveElementUsingIterator() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);

        Iterator<Integer> iterator = set.iterator();

        Integer element = iterator.next();
        iterator.remove();

        assertFalse(set.contains(element));
        assertEquals(2, set.size());
    }
    @Test
    void shouldDetectExternalModification() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);
        set.add(20);

        Iterator<Integer> iterator = set.iterator();

        set.add(30);

        assertThrows(ConcurrentModificationException.class,
                iterator::next);
    }
    @Test
    void shouldNotInvalidateIteratorWhenAddingDuplicate() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);

        Iterator<Integer> iterator = set.iterator();

        assertFalse(set.add(10));
        assertEquals(10, iterator.next());
    }
    @Test
    void shouldAddAllElements() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);
        set.add(20);

        assertTrue(set.addAll(List.of(20, 30, 40)));

        assertEquals(4, set.size());
        assertTrue(set.contains(30));
        assertTrue(set.contains(40));
    }

    @Test
    void shouldReturnFalseWhenAllElementsAlreadyExist() {
        MyHashSet<Integer> set = new MyHashSet<>();

        set.add(10);
        set.add(20);

        assertFalse(set.addAll(List.of(10, 20)));
        assertEquals(2, set.size());
    }

    @Test
    void shouldReturnFalseWhenAddingEmptyCollection() {
        MyHashSet<Integer> set = new MyHashSet<>();

        assertFalse(set.addAll(List.of()));
        assertTrue(set.isEmpty());
    }

    @Test
    void shouldAddAllFromAnotherHashSet() {
        MyHashSet<Integer> first = new MyHashSet<>();
        MyHashSet<Integer> second = new MyHashSet<>();

        first.add(10);
        second.add(20);
        second.add(30);

        assertTrue(first.addAll(second));
        assertEquals(3, first.size());
    }
    @Test
    void shouldEqualSetWithSameElements() {
        MyHashSet<Integer> first = new MyHashSet<>();
        MyHashSet<Integer> second = new MyHashSet<>();

        first.addAll(List.of(10, 20, 30));
        second.addAll(List.of(30, 20, 10));

        assertEquals(first, second);
    }








    @Test
    void shouldEqualSetRegardlessOfInsertionOrder() {
        MyHashSet<Integer> first = new MyHashSet<>();
        MyHashSet<Integer> second = new MyHashSet<>();

        first.addAll(List.of(10, 20, 30));
        second.addAll(List.of(30, 20, 10));

        assertEquals(first, second);
    }

    @Test
    void shouldNotEqualSetWithDifferentElements() {
        MyHashSet<Integer> first = new MyHashSet<>();
        MyHashSet<Integer> second = new MyHashSet<>();

        first.addAll(List.of(10, 20));
        second.addAll(List.of(10, 30));

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotEqualSetWithDifferentSize() {
        MyHashSet<Integer> first = new MyHashSet<>();
        MyHashSet<Integer> second = new MyHashSet<>();

        first.add(10);
        second.addAll(List.of(10, 20));

        assertNotEquals(first, second);
    }

    @Test
    void shouldEqualEmptySet() {
        assertEquals(new MyHashSet<>(), new MyHashSet<>());
    }

    @Test
    void shouldNotEqualNullOrDifferentType() {
        MyHashSet<Integer> set = new MyHashSet<>();

        assertNotEquals(set, null);
        assertNotEquals(set, "Java");
    }
}