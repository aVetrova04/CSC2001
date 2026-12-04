import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class HashTableTests {

    @Test
    public void testEmptyTable() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        assertEquals(0, map.size());
        assertFalse(map.contains(1));
    }

    @Test
    public void testEmptyTableOperations() {
        HashTable<String, Integer> map = HashTable.emptyTable();

        assertEquals(0, map.size());
        assertThrows(IllegalArgumentException.class,
                () -> map.getItem("A"));
        assertThrows(IllegalArgumentException.class,
                () -> map.removeItem("A"));
    }

    @Test
    public void testSetAndGetItem() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");

        assertEquals("Apple", map.getItem(1));
        assertEquals(1, map.size());
    }

    @Test
    public void testSetAndGetMultipleItems() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(2, "Orange");
        map.setItem(3, "Banana");

        assertEquals("Apple", map.getItem(1));
        assertEquals("Orange", map.getItem(2));
        assertEquals("Banana", map.getItem(3));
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
    public void testReplaceMultipleItems() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(2, "Orange");
        map.setItem(1, "Grape");
        map.setItem(2, "Pear");

        assertEquals("Grape", map.getItem(1));
        assertEquals("Pear", map.getItem(2));
        assertEquals(2, map.size());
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
    public void testMultipleCollisions() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(11, "Orange");
        map.setItem(21, "Banana");

        assertEquals("Apple", map.getItem(1));
        assertEquals("Orange", map.getItem(11));
        assertEquals("Banana", map.getItem(21));
        assertEquals(3, map.size());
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
    public void testRemoveFromCollisionChain() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(11, "Orange");
        map.setItem(21, "Banana");

        assertEquals("Orange", map.removeItem(11));
        assertEquals("Apple", map.getItem(1));
        assertEquals("Banana", map.getItem(21));
        assertEquals(2, map.size());
    }

    @Test
    public void testContains() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");

        assertTrue(map.contains(1));
        assertFalse(map.contains(2));
    }

    @Test
    public void testContainsAfterRemoval() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(2, "Orange");

        map.removeItem(1);

        assertFalse(map.contains(1));
        assertTrue(map.contains(2));
    }

    @Test
    public void testSize() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        assertEquals(0, map.size());

        map.setItem(1, "Apple");
        map.setItem(2, "Orange");

        assertEquals(2, map.size());
    }

    @Test
    public void testSizeAfterRemoval() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(2, "Orange");
        map.setItem(3, "Banana");

        map.removeItem(2);

        assertEquals(2, map.size());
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
    public void testMultipleResizes() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        for (int i = 0; i < 25; i++) {
            map.setItem(i, "Value" + i);
        }

        assertEquals(25, map.size());

        for (int i = 0; i < 25; i++) {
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
    public void testEntriesContainAllItems() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");
        map.setItem(2, "Orange");
        map.setItem(3, "Banana");

        HashNode<Integer, String> current = map.entries();
        int count = 0;

        boolean foundApple = false;
        boolean foundOrange = false;
        boolean foundBanana = false;

        while (current != null) {
            count++;

            if (current.value().equals("Apple")) {
                foundApple = true;
            }
            if (current.value().equals("Orange")) {
                foundOrange = true;
            }
            if (current.value().equals("Banana")) {
                foundBanana = true;
            }

            current = current.rest();
        }

        assertEquals(3, count);
        assertTrue(foundApple);
        assertTrue(foundOrange);
        assertTrue(foundBanana);
    }

    @Test
    public void testMissingKey() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        assertThrows(IllegalArgumentException.class,
                () -> map.getItem(1));

        assertThrows(IllegalArgumentException.class,
                () -> map.removeItem(1));
    }

    @Test
    public void testMissingKeyAfterInsertion() {
        HashTable<Integer, String> map = HashTable.emptyTable();

        map.setItem(1, "Apple");

        assertThrows(IllegalArgumentException.class,
                () -> map.getItem(2));

        assertThrows(IllegalArgumentException.class,
                () -> map.removeItem(2));

        assertEquals(1, map.size());
    }
}