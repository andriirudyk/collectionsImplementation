import com.example.queueImplementations.MyDeque;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;


public class MyDequeTest {
MyDeque<Integer> deque;
@BeforeEach
void setUp(){
    deque = new MyDeque<>();
}
    @Test
    void shouldReturnZeroSizeForEmptyDeque(){

        assertEquals(0,deque.size());
    }
    @Test
    void shouldReturnTrueForEmptyDeque() {


        assertTrue(deque.isEmpty());
    }
    @Test
    void shouldPushSingleElement(){

        deque.push(20);

        assertEquals(1, deque.size());
        assertFalse(deque.isEmpty());
    }
    @Test
    void shouldPushMultipleElements() {


        deque.push(10);
        deque.push(20);
        deque.push(30);

        assertEquals(3, deque.size());
    }
    @Test
    void shouldPeekSingleElement(){
    deque.push(10);
    assertEquals(10,deque.peek());
    }

    @Test
    void shouldPeekLastInsertedElement(){
        deque.push(10);
        deque.push(20);
        deque.push(30);
        assertEquals(30,deque.peek());
    }
    @Test
    void shouldReturnNullWhenPeekingEmptyDeque() {
        assertNull(deque.peek());
    }
    @Test
    void shouldPopSingleElement(){
    deque.push(10);
    assertEquals(10,deque.pop());
    assertEquals(0,deque.size());
    assertTrue(deque.isEmpty());
    }

    @Test
    void shouldPopElementsInLifoOrder() {
        deque.push(10);
        deque.push(20);
        deque.push(30);

        assertEquals(30,deque.pop());
        assertEquals(20,deque.pop());
        assertEquals(10,deque.pop());
        assertTrue(deque.isEmpty());
    }
    @Test
    void shouldThrowExceptionWhenPoppingEmptyDeque(){
    assertThrows(NoSuchElementException.class,() -> deque.pop());
    }
    @Test
    void shouldResizeWhenCapacityIsExceeded(){
    for(int i = 1; i<=20; i++){
        deque.push(i);
    }
        assertEquals(20, deque.size());
        assertEquals(20, deque.peek());
    }
    @Test
    void shouldPreserveElementsAfterResize(){
        for(int i = 1; i<=20; i++){
            deque.push(i);
        }

        for(int i = 20; i>=1; i--){
            assertEquals(i,deque.pop());
        }

        assertTrue(deque.isEmpty());
    }
    @Test
    void shouldThrowExceptionWhenPushingNull() {

        assertThrows(NullPointerException.class,
                () -> deque.push(null));

        assertEquals(0, deque.size());
    }
    @Test
    void shouldReturnEmptyDequeAfterClear(){
        deque.push(10);
        deque.push(20);
        deque.clear();
        assertTrue(deque.isEmpty());
        assertEquals(0,deque.size());
    }
    @Test
    void shouldAddLast() {
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);

        assertEquals(3, deque.size());
    }
    @Test
    void shouldAddFirst() {
        deque.addFirst(10);
        deque.addFirst(20);
        deque.addFirst(30);

        assertEquals(3, deque.size());
        assertFalse(deque.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenAddingNullFirst() {
        assertThrows(NullPointerException.class,
                () -> deque.addFirst(null));
    }
    @Test
    void shouldPeekFirstElement() {
        deque.addLast(10);
        deque.addLast(20);
        deque.addFirst(5);

        assertEquals(5, deque.peekFirst());
        assertEquals(3, deque.size());
    }

    @Test
    void shouldPeekLastElement() {
        deque.addLast(10);
        deque.addLast(20);
        deque.addFirst(5);

        assertEquals(20, deque.peekLast());
        assertEquals(3, deque.size());
    }


    @Test
    void shouldRemoveFirstElement() {
        deque.addLast(10);
        deque.addLast(20);
        deque.addFirst(5);

        assertEquals(5, deque.removeFirst());
        assertEquals(10, deque.peekFirst());
        assertEquals(2, deque.size());
    }

    @Test
    void shouldRemoveAllElementsFromFirst() {
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);

        assertEquals(10, deque.removeFirst());
        assertEquals(20, deque.removeFirst());
        assertEquals(30, deque.removeFirst());

        assertTrue(deque.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenRemovingFirstFromEmptyDeque() {
        assertThrows(NoSuchElementException.class,
                () -> deque.removeFirst());
    }
    @Test
    void shouldRemoveLastElement() {
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);

        assertEquals(30, deque.removeLast());
        assertEquals(20, deque.peekLast());
        assertEquals(2, deque.size());
    }

    @Test
    void shouldRemoveLastWhenTailIsZero() {
        deque.addFirst(10);
        deque.addFirst(20);
        deque.addFirst(30);

        assertEquals(10, deque.removeLast());
        assertEquals(20, deque.peekLast());
        assertEquals(2, deque.size());
    }

    @Test
    void shouldThrowExceptionWhenRemovingLastFromEmptyDeque() {
        assertThrows(NoSuchElementException.class,
                () -> deque.removeLast());
    }

}
