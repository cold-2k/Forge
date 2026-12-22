package swastik.storage;

import java.util.Map;
import java.util.HashMap;
import java.util.Objects;

public class InMemStorage {
    private final Map<String, Long> storage = new HashMap<>();

    // key validation
    private String processKey(String key) {
        // key must be non-null and must contain one character that is not whitespace
        Objects.requireNonNull(key, "key cannot be null");

        key = key.strip();
        if (key.isBlank()) {
            throw new IllegalArgumentException("key is blank");
        }

        return key;
    }

//    public void putAll(Map<String, Long> map) {
//        for (Map.Entry<String, Long> entry : map.entrySet()) {
//            put(entry.getKey(), entry.getValue());
//        }
//    }

    public void put(String key, long value) {
        storage.put(processKey(key), value);
    }

    public Long get(String key) {
        return storage.get(processKey(key));
    }

    public boolean contains(String key) {
        return storage.containsKey(processKey(key));
    }

    public void delete(String key) {
        storage.remove(processKey(key));
    }
}