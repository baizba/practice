package practice.lru;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class LRUCacheTest {

    private final LRUCache cache = new LRUCache(3);

    @Test
    public void testCache() {

        cache.put("key1", "value1");
        cache.put("key2", "value2");
        cache.put("key3", "value3");

        //basic cache function
        assertEquals("value1", cache.get("key1"));
        assertEquals("value2", cache.get("key2"));
        assertEquals("value3", cache.get("key3"));

        //LRU cache function
        cache.put("key4", "value4");
        assertNull(cache.get("key1"));

        cache.put("key5", "value5");
        assertNull(cache.get("key2"));

        cache.clear();

        cache.put("A", "1");
        cache.put("B", "2");
        cache.put("C", "3");
        cache.put("A", "10");
        cache.put("D", "4");

        assertEquals("10", cache.get("A"));
        assertNull(cache.get("B"));
        assertEquals("3", cache.get("C"));
        assertEquals("4", cache.get("D"));
    }

}