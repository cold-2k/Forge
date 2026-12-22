package swastik.storage;

import java.util.HashMap;
import java.util.Map;

public class Transaction {
    private final InMemStorage storage;
    private final Map<String, Long> pendingWrites = new HashMap<>();
    private TransactionState state = TransactionState.ACTIVE;

    // constructor

    public Transaction(InMemStorage storage) {
        this.storage = storage;
    }

    // private methods

    private void checkTransactionState() {
        if (state != TransactionState.ACTIVE) {
            throw new IllegalStateException(
                    "Transaction state is not ACTIVE, current state: " + state
            );
        }
    }

    // operational methods

    Long read(String key) {
        checkTransactionState();
        if (pendingWrites.containsKey(key)) {
            return pendingWrites.get(key);
        }
        return storage.get(key);
    }

    void write(String key, long value) {
        checkTransactionState();
        pendingWrites.put(key, value);
    }

    void commit() {
        checkTransactionState();
        for (Map.Entry<String, Long> entry : pendingWrites.entrySet()) {
            storage.put(entry.getKey(), entry.getValue());
        }
        pendingWrites.clear();
        this.state = TransactionState.COMMITED;
    }

    void rollback() {
        checkTransactionState();
        pendingWrites.clear();
        this.state = TransactionState.ROLLED_BACK;
    }
}
