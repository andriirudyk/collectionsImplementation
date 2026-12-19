import com.example.mapImplementations.MyHashMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

//pros and cons підходу TDD розібрати
//pros and cons підходу TDD розібрати
//pros and cons підходу TDD розібрати
//pros and cons підходу TDD розібрати
//pros and cons підходу TDD розібрати

public class MyHashMapTest {
    MyHashMap<String, Integer> map;
    @BeforeEach
    void setUp(){
        map = new MyHashMap<>();
    }

    @Test
    void shouldBeEmptyWhenCreated(){
        assertTrue(map.isEmpty());
        assertEquals(0,map.size());
    }

    @Test
    void shouldInsertAndRetrieveEntry() {
            Integer previous = map.put("java", 10);
            assertNull(previous);
            assertEquals(10, map.get("java"));
            assertEquals(1, map.size());
            assertFalse(map.isEmpty());
    }

    @Test
    void shouldUpdateExistingKey() {
        map.put("java",10);
        Integer previous = map.put("java", 20);
       assertEquals(20,map.get("java"));
       assertEquals(10,previous);
       assertEquals(1,map.size());
    }
    @Test
    void shouldHandleHashCollisions() {
        assertNull(map.put("FB", 10));
        assertNull(map.put("Ea", 20));

        assertEquals(10, map.get("FB"));
        assertEquals(20, map.get("Ea"));
        assertEquals(2, map.size());
    }
    @Test
    void shouldUpdateKeyInsideCollisionChain() {
        assertNull(map.put("FB", 10));
        assertNull(map.put("Ea", 20));
        assertEquals(10,map.put("FB", 50));
        assertEquals(50, map.get("FB"));
        assertEquals(20, map.get("Ea"));
        assertEquals(2, map.size());
    }
    @Test
    void shouldReturnNullForNonexistentKey() {
        // Insert "java" with value 10
        assertNull(map.put("java",10));

        // Retrieve "python" and check that it returns null
        assertNull(map.get("python"));
        // Verify that size is still 1
        assertEquals(1,map.size());
    }
    @Test
    void shouldReturnNullForNonexistentKeyInCollisionChain() {
        // Insert "FB" with value 10
        map.put("FB",10);
        // Insert "Ea" with value 20
        map.put("Ea",20);
        // Verify that get("G#") returns null
        assertNull(map.get("G#"));
        // Verify that size is still 2
        assertEquals(2,map.size());
    }
    @Test
    void containsKeyTest(){
        map.put("java",10);
        assertTrue(map.containsKey("java"));
        assertFalse(map.containsKey("python"));
    }
    @Test
    void shouldFindKeyInsideCollisionChain() {
        map.put("FB", 10);
        map.put("Ea", 20);

        // Check that "FB" exists
        assertTrue(map.containsKey("FB"));
        // Check that "Ea" exists
       assertTrue(map.containsKey("Ea"));
        // Check that "G#" doesn't exist
        assertFalse(map.containsKey("G#"));
    }
    @Test
    void shouldFindKeyWithNullValue() {
        map.put("java", null);

        // Verify that get("java") returns null
        assertNull(map.get("java"));

        // Verify that containsKey("java") returns true
        assertTrue(map.containsKey("java"));
        // Verify that size is 1
        assertEquals(1,map.size());
    }
    @Test
    void shouldRemoveExistingEntry() {

        map.put("FB",10);

        assertEquals(10,map.remove("FB"));
        assertNull(map.get("FB"));
        assertFalse(map.containsKey("FB"));
        assertEquals(0,map.size());
        assertTrue(map.isEmpty());

    }
    @Test
    void shouldSupportNullKey() {

        map.put(null,10);

        assertEquals(10,map.get(null));

        assertTrue(map.containsKey(null));

        assertEquals(1,map.size());
    }
    @Test
    void shouldUpdateNullKey() {

        map.put(null,10);

        map.put(null,20);

        assertEquals(20,map.put(null,10));

        assertEquals(10,map.get(null));

        assertEquals(1,map.size());
    }
    @Test
    void shouldRemoveNullKey() {

        map.put(null,10);

        map.remove(null);

        assertFalse(map.containsKey(null));

        assertEquals(0,map.size());
    }
    @Test
    void shouldResizeWhenThresholdIsExceeded() {
        assertEquals(16, map.capacity());

        for (int i = 0; i < 13; i++) {
            map.put("key" + i, i);
        }

        assertEquals(32, map.capacity());
        assertEquals(13, map.size());

        for (int i = 0; i < 13; i++) {
            assertEquals(i, map.get("key" + i));
        }
    }
    @Test
    void shouldResizeMultipleTimes() {
        for (int i = 0; i < 100; i++) {
            map.put("key" + i, i);
        }

        assertEquals(256,map.capacity());


        assertEquals(100,map.size());

        for (int i = 0; i < 100; i++) {
            assertEquals(i, map.get("key" + i));
        }
    }
    @Test
    void shouldClearMap() {

        map.put("FB",10);
        map.put("Ea",20);
        map.put("java",30);



        map.clear();


        assertEquals(0,map.size());

        assertTrue(map.isEmpty());

        assertFalse(map.containsKey("FB"));
        assertFalse(map.containsKey("Ea"));
        assertFalse(map.containsKey("java"));


        assertEquals(16,map.capacity());
    }
    @Test
    void shouldIterateOverKeys() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("Java", 10);
        map.put("Python", 20);
        map.put("Kotlin", 30);

        Iterator<String> iterator = map.keyIterator();
        Set<String> keys = new HashSet<>();

        while (iterator.hasNext()) {
            keys.add(iterator.next());
        }

        assertEquals(Set.of("Java", "Python", "Kotlin"), keys);
    }
    @Test
    void shouldIterateOverCollidingKeys() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("FB", 10);
        map.put("Ea", 20);

        Iterator<String> iterator = map.keyIterator();
        Set<String> keys = new HashSet<>();

        while (iterator.hasNext()) {
            keys.add(iterator.next());
        }

        assertEquals(Set.of("FB", "Ea"), keys);
    }
    @Test
    void shouldHaveNoNextWhenMapIsEmpty() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        assertFalse(map.keyIterator().hasNext());
    }

    @Test
    void shouldThrowExceptionWhenIteratorIsExhausted() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        Iterator<String> iterator = map.keyIterator();

        assertThrows(NoSuchElementException.class, iterator::next);
    }
    @Test
    void shouldDetectNewKeyDuringIteration() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("Java", 10);

        Iterator<String> iterator = map.keyIterator();

        map.put("Python", 20);

        assertThrows(ConcurrentModificationException.class,
                iterator::next);
    }

    @Test
    void shouldAllowUpdatingExistingValue() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("Java", 10);

        Iterator<String> iterator = map.keyIterator();

        map.put("Java", 99);

        assertEquals("Java", iterator.next());
    }

    @Test
    void shouldDetectRemovalDuringIteration() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("Java", 10);
        map.put("Python", 20);

        Iterator<String> iterator = map.keyIterator();

        map.remove("Java");

        assertThrows(ConcurrentModificationException.class,
                iterator::next);
    }
}
