import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class HashTableTests {

    @Test
    public void testEmptyTable() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        assertEquals(0, map.size());
    }

    @Test
    public void testSetAndGetItem() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");

        assertEquals("Apple", map.getItem(1));
        assertEquals(1, map.size());
    }

    @Test
    public void testReplaceItem() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(1, "Orange");

        assertEquals("Orange", map.getItem(1));
        assertEquals(1, map.size());
    }

    @Test
    public void testCollision() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(11, "Orange");

        assertEquals("Apple", map.getItem(1));
        assertEquals("Orange", map.getItem(11));
    }

    @Test
    public void testRemoveItem() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");

        assertEquals("Apple", map.removeItem(1));
        assertEquals(0, map.size());
        assertFalse(map.contains(1));
    }

    @Test
    public void testContains() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");

        assertTrue(map.contains(1));
        assertFalse(map.contains(2));
    }

    @Test
    public void testResize() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        for (int i = 0; i < 11; i++) {
            map.setItem(i, "Value" + i);
        }

        assertEquals(11, map.size());

        for (int i = 0; i < 11; i++) {
            assertEquals("Value" + i, map.getItem(i));
        }
    }

    @Test
    public void testEntries() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(2, "Orange");

        HashNode<Integer, String> entries = map.entries();

        assertNotNull(entries);
        assertEquals(2, map.size());
    }

    @Test
    public void testMissingKey() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        assertThrows(IllegalArgumentException.class,
                () -> map.getItem(1));

        assertThrows(IllegalArgumentException.class,
                () -> map.removeItem(1));
    }
}