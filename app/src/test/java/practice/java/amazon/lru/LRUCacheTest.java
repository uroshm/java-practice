package practice.java.amazon.lru;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LRUCacheTest {

    @ParameterizedTest
    @ValueSource(ints = { 0, -1 })
    void rejectsNonPositiveCapacity(int capacity) {
        assertThrows(IllegalArgumentException.class, () -> new LRUCache(capacity));
    }

    @Test
    void returnsNullForMissingKey() {
        var cache = new LRUCache(2);

        assertNull(cache.get(42));
        cache.put(1, 10);
        assertNull(cache.get(42));
        assertEquals(10, cache.get(1));
    }

    @Test
    void retainsEntriesUpToCapacity() {
        var cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        assertEquals(10, cache.get(1));
        assertEquals(20, cache.get(2));
    }

    @Test
    void evictsLeastRecentlyInsertedEntryWhenThereAreNoReads() {
        var cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);

        assertNull(cache.get(1));
        assertEquals(20, cache.get(2));
        assertEquals(30, cache.get(3));
    }

    @Test
    void successfulGetProtectsEntryFromNextEviction() {
        var cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);
        assertEquals(10, cache.get(1));
        cache.put(3, 30);

        assertNull(cache.get(2));
        assertEquals(10, cache.get(1));
        assertEquals(30, cache.get(3));
    }

    @Test
    void updateChangesValueAndRecencyWithoutEvictingAnotherEntry() {
        var cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(1, 100);
        // Reading 2 also proves the update kept it in the cache.
        assertEquals(20, cache.get(2));
        assertEquals(100, cache.get(1));

        // Make 1 least recent again, then refresh it through put alone.
        assertEquals(20, cache.get(2));
        cache.put(1, 101);
        cache.put(3, 30);

        assertNull(cache.get(2));
        assertEquals(101, cache.get(1));
        assertEquals(30, cache.get(3));
    }

    @Test
    void missingGetDoesNotChangeEvictionOrder() {
        var cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);
        assertNull(cache.get(99));
        cache.put(3, 30);

        assertNull(cache.get(1));
        assertEquals(20, cache.get(2));
        assertEquals(30, cache.get(3));
    }

    @Test
    void handlesCapacityOneAndRepeatedReadsAndUpdates() {
        var cache = new LRUCache(1);

        cache.put(1, 10);
        assertEquals(10, cache.get(1));
        assertEquals(10, cache.get(1));
        cache.put(1, 100);
        cache.put(1, 101);
        assertEquals(101, cache.get(1));
        cache.put(2, 20);

        assertNull(cache.get(1));
        assertEquals(20, cache.get(2));
    }

    @Test
    void canReinsertAnEvictedKey() {
        var cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);
        assertNull(cache.get(1));
        cache.put(1, 100);

        assertNull(cache.get(2));
        assertEquals(30, cache.get(3));
        assertEquals(100, cache.get(1));
    }

    @Test
    void supportsZeroAndNegativeKeysAndValues() {
        var cache = new LRUCache(2);

        cache.put(0, 0);
        cache.put(-1, -10);
        assertEquals(0, cache.get(0));
        cache.put(42, -20);

        assertNull(cache.get(-1));
        assertEquals(0, cache.get(0));
        assertEquals(-20, cache.get(42));
    }
}
