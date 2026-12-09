import com.example.MyHashMap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
        // Arrange
        map.put("FB",10);
        // Act
        assertEquals(10,map.remove("FB"));
        assertNull(map.get("FB"));
        assertFalse(map.containsKey("FB"));
        assertEquals(0,map.size());
        assertTrue(map.isEmpty());
        // Assert
    }
}
