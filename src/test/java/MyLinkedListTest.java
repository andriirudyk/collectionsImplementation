import com.example.listImplementations.MyLinkedList;
import org.junit.jupiter.api.*;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class MyLinkedListTest {
    private MyLinkedList<Integer> listOf(Integer... elements) {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        for (Integer element : elements) {
            list.add(element);
        }

        return list;
    }

    @Test
    void shouldAddFirstElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertTrue(list.add(10));
        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
    }

    @Test
    void shouldAddMultipleElements() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
    }

    @Test
    void shouldAllowNullElements() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertTrue(list.add(null));
        assertEquals(1, list.size());
    }

    @Test
    void shouldGetElementByIndex() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void shouldThrowExceptionWhenIndexIsNegative() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(-1));
    }

    @Test
    void shouldThrowExceptionWhenIndexIsTooLarge() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(1));
    }

    @Test
    void shouldThrowExceptionWhenListIsEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(0));
    }

    @Test
    void shouldAddElementInTheMiddle() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        list.add(1, 99);

        assertEquals(10, list.get(0));
        assertEquals(99, list.get(1));
        assertEquals(20, list.get(2));
        assertEquals(30, list.get(3));
        assertEquals(4, list.size());
    }

    @Test
    void shouldAddElementAtBeginning() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);
        list.add(20);

        list.add(0, 99);

        assertEquals(99, list.get(0));
        assertEquals(10, list.get(1));
        assertEquals(20, list.get(2));
        assertEquals(3, list.size());
    }

    @Test
    void shouldAddElementAtEnd() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);
        list.add(20);

        list.add(2, 99);

        assertEquals(99, list.get(2));
        assertEquals(3, list.size());
    }

    @Test
    void shouldAddElementToEmptyList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(0, 99);

        assertEquals(99, list.get(0));
        assertEquals(1, list.size());
    }

    @Test
    void shouldThrowExceptionWhenAddingAtInvalidIndex() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.add(-1, 99));

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.add(2, 99));
    }

    @Test
    void shouldRemoveElementFromMiddle() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(20, list.remove(1));

        assertEquals(10, list.get(0));
        assertEquals(30, list.get(1));
        assertEquals(2, list.size());
    }

    @Test
    void shouldRemoveFirstElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(10, list.remove(0));
        assertEquals(20, list.get(0));
        assertEquals(30, list.get(1));
        assertEquals(2, list.size());
    }

    @Test
    void shouldRemoveLastElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(30, list.remove(2));
        assertEquals(20, list.get(1));
        assertEquals(2, list.size());
    }

    @Test
    void shouldRemoveOnlyElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);

        assertEquals(10, list.remove(0));
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());

        list.add(99);
        assertEquals(99, list.get(0));
    }

    @Test
    void shouldThrowExceptionWhenRemovingInvalidIndex() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(-1));

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(1));
    }

    @Test
    void shouldReturnIndexOfElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(0, list.indexOf(10));
        assertEquals(1, list.indexOf(20));
        assertEquals(2, list.indexOf(30));
    }

    @Test
    void shouldReturnFirstOccurrence() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(20);

        assertEquals(1, list.indexOf(20));
    }



    @Test
    void shouldReturnMinusOneWhenListIsEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertEquals(-1, list.indexOf(10));
    }

    @Test
    void shouldFindNullElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(null);
        list.add(30);

        assertEquals(1, list.indexOf(null));
    }
    @Test
    void shouldReturnLastOccurrence() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);
        list.add(40);

        assertEquals(3, list.lastIndexOf(20));
    }

    @Test
    void shouldReturnIndexOfSingleOccurrence() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(1, list.lastIndexOf(20));
    }

    @Test
    void shouldReturnMinusOneWhenElementNotFound() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);

        assertEquals(-1, list.lastIndexOf(99));
    }


    @Test
    void shouldFindLastNullElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(null);
        list.add(20);
        list.add(null);

        assertEquals(2, list.lastIndexOf(null));
    }
    @Test
    void shouldContainExistingElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);

        assertTrue(list.contains(20));
    }

    @Test
    void shouldNotContainMissingElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);

        assertFalse(list.contains(99));
    }

    @Test
    void shouldNotContainElementWhenEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertFalse(list.contains(10));
    }

    @Test
    void shouldContainNullElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(null);

        assertTrue(list.contains(null));
    }
    @Test
    void shouldRemoveElementByValue() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.remove(Integer.valueOf(20)));

        assertEquals(2, list.size());
        assertFalse(list.contains(20));
    }

    @Test
    void shouldRemoveOnlyFirstOccurrence() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);

        assertTrue(list.remove(Integer.valueOf(20)));

        assertEquals(3, list.size());
        assertEquals(10, list.get(0));
        assertEquals(30, list.get(1));
        assertEquals(20, list.get(2));
    }

    @Test
    void shouldReturnFalseWhenElementNotFound() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);

        assertFalse(list.remove(Integer.valueOf(99)));
        assertEquals(1, list.size());
    }

    @Test
    void shouldRemoveNullElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(null);

        assertTrue(list.remove(null));
        assertEquals(1, list.size());
    }

    @Test
    void shouldReturnFalseWhenListIsEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertFalse(list.remove(Integer.valueOf(10)));
    }
    @Test
    void shouldClearList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        list.clear();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
        assertFalse(list.contains(10));
        assertFalse(list.contains(20));
        assertFalse(list.contains(30));
    }

    @Test
    void shouldClearEmptyList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.clear();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void shouldAddElementAfterClear() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);

        list.clear();
        list.add(30);

        assertEquals(1, list.size());
        assertEquals(30, list.get(0));
    }
    @Test
    void shouldIterateOverElements() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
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
    void shouldSupportEnhancedForLoop() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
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
    void shouldThrowExceptionWhenIteratorIsExhausted() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        Iterator<Integer> iterator = list.iterator();

        assertThrows(NoSuchElementException.class,
                iterator::next);
    }
    @Test
    void shouldRemoveElementUsingIterator() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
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
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);

        Iterator<Integer> iterator = list.iterator();

        assertThrows(IllegalStateException.class,
                iterator::remove);
    }
    @Test
    void shouldThrowExceptionWhenRemoveCalledTwice() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);

        Iterator<Integer> iterator = list.iterator();

        iterator.next();
        iterator.remove();

        assertThrows(IllegalStateException.class,
                iterator::remove);
    }
    @Test
    void shouldCreateEmptyList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void shouldReturnMinusOneWhenIndexOfElementNotFound() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(-1, list.indexOf(99));
    }

    @Test
    void shouldReturnMinusOneWhenLastIndexOfEmptyList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertEquals(-1, list.lastIndexOf(10));
    }

    @Test
    void shouldNotChangeSizeWhenSearching() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(0, list.lastIndexOf(10));
        assertEquals(-1, list.lastIndexOf(99));
        assertEquals(3, list.size());
    }

    @Test
    void shouldCompareElementsByValue() {
        MyLinkedList<String> list = new MyLinkedList<>();

        list.add(new String("Java"));

        assertTrue(list.contains(new String("Java")));
        assertEquals(0, list.indexOf(new String("Java")));
        assertEquals(0, list.lastIndexOf(new String("Java")));
        assertTrue(list.remove(new String("Java")));
        assertTrue(list.isEmpty());
    }
    @Test
    void shouldReplaceElement() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(20, list.set(1, 99));

        assertEquals(10, list.get(0));
        assertEquals(99, list.get(1));
        assertEquals(30, list.get(2));
        assertEquals(3, list.size());
    }

    @Test
    void shouldReplaceFirstAndLastElements() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(10, list.set(0, 100));
        assertEquals(30, list.set(2, 300));

        assertEquals(100, list.getFirst());
        assertEquals(300, list.getLast());
        assertEquals(3, list.size());
    }

    @Test
    void shouldSetNullElement() {
        MyLinkedList<Integer> list = listOf(10, 20);

        assertEquals(20, list.set(1, null));
        assertNull(list.get(1));
        assertEquals(2, list.size());
    }

    @Test
    void shouldThrowExceptionWhenSettingInvalidIndex() {
        MyLinkedList<Integer> list = listOf(10, 20);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.set(-1, 99));

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.set(2, 99));
    }

    @Test
    void shouldThrowExceptionWhenSettingEmptyList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.set(0, 99));
    }
    @Test
    void shouldHaveNoNextElementWhenIteratorIsEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertFalse(list.iterator().hasNext());
    }

    @Test
    void shouldThrowExceptionAfterConsumingAllElements() {
        MyLinkedList<Integer> list = listOf(10);

        Iterator<Integer> iterator = list.iterator();

        assertEquals(10, iterator.next());
        assertFalse(iterator.hasNext());

        assertThrows(NoSuchElementException.class,
                iterator::next);
    }

    @Test
    void shouldIterateOverNullElements() {
        MyLinkedList<Integer> list = listOf(10, null, 30);

        Iterator<Integer> iterator = list.iterator();

        assertEquals(10, iterator.next());
        assertTrue(iterator.hasNext());
        assertNull(iterator.next());
        assertEquals(30, iterator.next());
        assertFalse(iterator.hasNext());
    }

    @Test
    void shouldRemoveAllElementsUsingIterator() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()) {
            iterator.next();
            iterator.remove();
        }

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertNull(list.peekFirst());
        assertNull(list.peekLast());

        list.add(99);

        assertEquals(99, list.getFirst());
        assertEquals(99, list.getLast());
    }

    @Test
    void shouldSupportIndependentIterators() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        Iterator<Integer> first = list.iterator();
        Iterator<Integer> second = list.iterator();

        assertEquals(10, first.next());
        assertEquals(20, first.next());

        assertEquals(10, second.next());
        assertEquals(30, first.next());
        assertEquals(20, second.next());
    }
    @Test
    void shouldDetectExternalAddition() {
        MyLinkedList<Integer> list = listOf(10, 20);

        Iterator<Integer> iterator = list.iterator();

        list.add(30);

        assertThrows(ConcurrentModificationException.class,
                iterator::next);
    }

    @Test
    void shouldDetectExternalIndexedAddition() {
        MyLinkedList<Integer> list = listOf(10, 20);

        Iterator<Integer> iterator = list.iterator();

        list.add(1, 99);

        assertThrows(ConcurrentModificationException.class,
                iterator::next);
    }

    @Test
    void shouldDetectExternalRemoval() {
        MyLinkedList<Integer> list = listOf(10, 20);

        Iterator<Integer> iterator = list.iterator();

        list.remove(0);

        assertThrows(ConcurrentModificationException.class,
                iterator::next);
    }

    @Test
    void shouldDetectExternalRemovalByValue() {
        MyLinkedList<Integer> list = listOf(10, 20);

        Iterator<Integer> iterator = list.iterator();

        list.remove(Integer.valueOf(20));

        assertThrows(ConcurrentModificationException.class,
                iterator::next);
    }

    @Test
    void shouldDetectClearDuringIteration() {
        MyLinkedList<Integer> list = listOf(10, 20);

        Iterator<Integer> iterator = list.iterator();

        list.clear();

        assertThrows(ConcurrentModificationException.class,
                iterator::next);
    }

    @Test
    void shouldDetectModificationBeforeIteratorRemove() {
        MyLinkedList<Integer> list = listOf(10, 20);

        Iterator<Integer> iterator = list.iterator();

        iterator.next();
        list.add(30);

        assertThrows(ConcurrentModificationException.class,
                iterator::remove);
    }

    @Test
    void shouldAllowSetDuringIteration() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        Iterator<Integer> iterator = list.iterator();

        list.set(1, 99);

        assertEquals(10, iterator.next());
        assertEquals(99, iterator.next());
        assertEquals(30, iterator.next());
    }

    @Test
    void shouldNotInvalidateIteratorAfterFailedRemoval() {
        MyLinkedList<Integer> list = listOf(10, 20);

        Iterator<Integer> iterator = list.iterator();

        assertFalse(list.remove(Integer.valueOf(99)));

        assertEquals(10, iterator.next());
        assertEquals(20, iterator.next());
    }

    @Test
    void shouldInvalidateOtherIteratorAfterRemoval() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        Iterator<Integer> first = list.iterator();
        Iterator<Integer> second = list.iterator();

        first.next();
        first.remove();

        assertEquals(20, first.next());

        assertThrows(ConcurrentModificationException.class,
                second::next);
    }
    @Test
    void shouldAddFirstUsingDequeMethod() {
        MyLinkedList<Integer> list = listOf(10, 20);

        list.addFirst(5);

        assertIterableEquals(List.of(5, 10, 20), list);
        assertEquals(3, list.size());
    }

    @Test
    void shouldAddLastUsingDequeMethod() {
        MyLinkedList<Integer> list = listOf(10, 20);

        list.addLast(30);

        assertIterableEquals(List.of(10, 20, 30), list);
        assertEquals(3, list.size());
    }

    @Test
    void shouldAddFirstToEmptyList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addFirst(10);

        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
        assertEquals(1, list.size());
    }

    @Test
    void shouldAddLastToEmptyList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addLast(10);

        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
        assertEquals(1, list.size());
    }
    @Test
    void shouldGetFirstAndLastElements() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(10, list.getFirst());
        assertEquals(30, list.getLast());
        assertEquals(3, list.size());
    }

    @Test
    void shouldThrowExceptionWhenGettingFromEmptyDeque() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertThrows(NoSuchElementException.class,
                list::getFirst);

        assertThrows(NoSuchElementException.class,
                list::getLast);
    }
    @Test
    void shouldRemoveFirstUsingDequeMethod() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(10, list.removeFirst());

        assertEquals(20, list.getFirst());
        assertEquals(30, list.getLast());
        assertEquals(2, list.size());
    }

    @Test
    void shouldRemoveLastUsingDequeMethod() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(30, list.removeLast());

        assertEquals(10, list.getFirst());
        assertEquals(20, list.getLast());
        assertEquals(2, list.size());
    }

    @Test
    void shouldThrowExceptionWhenRemovingFromEmptyDeque() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertThrows(NoSuchElementException.class,
                list::removeFirst);

        assertThrows(NoSuchElementException.class,
                list::removeLast);
    }

    @Test
    void shouldRemoveSingleElementFromBothEnds() {
        MyLinkedList<Integer> list = listOf(10);

        assertEquals(10, list.removeFirst());
        assertTrue(list.isEmpty());

        list.addFirst(20);

        assertEquals(20, list.removeLast());
        assertTrue(list.isEmpty());

        assertNull(list.peekFirst());
        assertNull(list.peekLast());
    }
    @Test
    void shouldPeekFirstAndLastElements() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(10, list.peekFirst());
        assertEquals(30, list.peekLast());
        assertEquals(3, list.size());
    }

    @Test
    void shouldReturnNullWhenPeekingEmptyDeque() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertNull(list.peekFirst());
        assertNull(list.peekLast());
        assertTrue(list.isEmpty());
    }
    @Test
    void shouldPollFirstElement() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(10, list.pollFirst());
        assertEquals(20, list.getFirst());
        assertEquals(2, list.size());
    }

    @Test
    void shouldPollLastElement() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(30, list.pollLast());
        assertEquals(20, list.getLast());
        assertEquals(2, list.size());
    }

    @Test
    void shouldReturnNullWhenPollingEmptyDeque() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertNull(list.pollFirst());
        assertNull(list.pollLast());
        assertEquals(0, list.size());
    }

    @Test
    void shouldPollStoredNullElement() {
        MyLinkedList<Integer> list = listOf(null, 10);

        assertNull(list.pollFirst());
        assertEquals(1, list.size());
        assertEquals(10, list.getFirst());
    }
    @Test
    void shouldOfferFirstElement() {
        MyLinkedList<Integer> list = listOf(10, 20);

        assertTrue(list.offerFirst(5));

        assertEquals(5, list.getFirst());
        assertEquals(3, list.size());
    }

    @Test
    void shouldOfferLastElement() {
        MyLinkedList<Integer> list = listOf(10, 20);

        assertTrue(list.offerLast(30));

        assertEquals(30, list.getLast());
        assertEquals(3, list.size());
    }

    @Test
    void shouldOfferElementsToEmptyDeque() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertTrue(list.offerFirst(10));
        assertEquals(10, list.pollLast());

        assertTrue(list.offerLast(20));
        assertEquals(20, list.pollFirst());

        assertTrue(list.isEmpty());
    }
    @Test
    void shouldFollowFIFOOrder() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertTrue(list.offer(10));
        assertTrue(list.offer(20));
        assertTrue(list.offer(30));

        assertEquals(10, list.poll());
        assertEquals(20, list.poll());
        assertEquals(30, list.poll());

        assertNull(list.poll());
        assertTrue(list.isEmpty());
    }

    @Test
    void shouldRemoveFirstElementUsingQueueRemove() {
        MyLinkedList<Integer> list = listOf(10, 20, 30);

        assertEquals(10, list.remove());
        assertEquals(20, list.peek());
        assertEquals(2, list.size());
    }

    @Test
    void shouldRetrieveQueueElementWithoutRemoving() {
        MyLinkedList<Integer> list = listOf(10, 20);

        assertEquals(10, list.peek());
        assertEquals(10, list.element());

        assertEquals(2, list.size());
    }

    @Test
    void shouldHandleEmptyQueue() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertNull(list.poll());
        assertNull(list.peek());

        assertThrows(NoSuchElementException.class,
                list::remove);

        assertThrows(NoSuchElementException.class,
                list::element);
    }
}
