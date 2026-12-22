package swastik.storage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InMemStorageTest {
    // tests for basic functioning of in-mem storage

    // add pair and retrieve value
    @Test
    void shouldStoreAndRetrieve() {
        InMemStorage storage = new InMemStorage();
        storage.put("A", 1000L);
        assertEquals(1000L, storage.get("A"));
    }

    // get null value for non-existing key
    @Test
    void shouldReturnNullForMissingKey() {
        InMemStorage storage = new InMemStorage();
        assertNull(storage.get("A"));
    }

    //
    @Test
    void shouldCheckIfKeyExists() {
        InMemStorage storage = new InMemStorage();
        assertFalse(storage.contains("A"));
    }

    @Test
    void shouldDeleteIfKeyExists() {
        InMemStorage storage = new InMemStorage();
        storage.put("A", 1000L);
        storage.delete("A");
        assertFalse(storage.contains("A"));
        assertNull(storage.get("A"));
    }

    @Test
    void shouldOverwriteExistingValue() {
        InMemStorage storage = new InMemStorage();
        storage.put("A", 1000L);
        storage.put("A", 2000L);

        assertEquals(2000L, storage.get("A"));
    }

    // tests for key validation

    @Test
    void shouldRejectNullKey() {
        InMemStorage storage = new InMemStorage();
        assertThrows(NullPointerException.class, () -> storage.put(null, 1000L));
    }

    @Test
    void shouldRejectEmptyKey() {
        InMemStorage storage = new InMemStorage();
        assertThrows(IllegalArgumentException.class, () -> storage.put("", 1000L));
    }

    @Test
    void shouldTrimWhitespace() {
        InMemStorage storage = new InMemStorage();
        storage.put("   A ", 1234L);
        assertEquals(1234L, storage.get("A"));
    }
}
