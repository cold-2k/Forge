
package swastik.storage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void shouldReadFromStorageWhenNoPendingWritesExist() {
        var storage = new InMemStorage();
        storage.put("A", 1000L);

        var txn = new Transaction(storage);

        assertEquals(1000L, txn.read("A"));
    }

    @Test
    void shouldReturnNullForMissingKey() {
        var txn = new Transaction(new InMemStorage());

        assertNull(txn.read("A"));
    }

    @Test
    void shouldNotModifyStorageBeforeCommit() {
        var storage = new InMemStorage();
        var txn = new Transaction(storage);

        txn.write("A", 1000L);

        assertNull(storage.get("A"));
    }

    @Test
    void shouldReadOwnPendingWrites() {
        var txn = new Transaction(new InMemStorage());

        txn.write("A", 1000L);
        txn.write("A", 2000L);

        assertEquals(2000L, txn.read("A"));
    }

    @Test
    void shouldApplyPendingWritesOnCommit() {
        var storage = new InMemStorage();
        var txn = new Transaction(storage);

        txn.write("A", 1000L);
        txn.write("B", 2000L);
        txn.commit();

        assertEquals(1000L, storage.get("A"));
        assertEquals(2000L, storage.get("B"));
    }

    @Test
    void shouldClearPendingWritesAfterCommit() {
        var storage = new InMemStorage();
        var txn = new Transaction(storage);

        txn.write("A", 2000L);
        txn.commit();

        assertEquals(2000L, storage.get("A"));
        assertThrows(IllegalStateException.class, () -> txn.read("A"));
    }

    @Test
    void shouldDiscardPendingWritesOnRollback() {
        var storage = new InMemStorage();
        var txn = new Transaction(storage);

        txn.write("A", 1000L);
        txn.rollback();

        assertNull(storage.get("A"));
    }

    @Test
    void shouldPreserveOriginalValueAfterRollback() {
        var storage = new InMemStorage();
        storage.put("A", 1000L);

        var txn = new Transaction(storage);
        txn.write("A", 2000L);
        txn.rollback();

        assertEquals(1000L, storage.get("A"));
    }

    @Test
    void shouldAllowNewTransactionAfterCommit() {
        var storage = new InMemStorage();

        var txn1 = new Transaction(storage);
        txn1.write("A", 1000L);
        txn1.commit();

        var txn2 = new Transaction(storage);
        txn2.write("A", 2000L);

        assertEquals(2000L, txn2.read("A"));
    }

    @Test
    void shouldAllowNewTransactionAfterRollback() {
        var storage = new InMemStorage();

        var txn1 = new Transaction(storage);
        txn1.write("A", 1000L);
        txn1.rollback();

        var txn2 = new Transaction(storage);
        txn2.write("A", 2000L);

        assertEquals(2000L, txn2.read("A"));
    }

    @Test
    void shouldRejectReadAfterCommit() {
        var txn = new Transaction(new InMemStorage());
        txn.commit();

        assertThrows(IllegalStateException.class, () -> txn.read("A"));
    }

    @Test
    void shouldRejectWriteAfterCommit() {
        var txn = new Transaction(new InMemStorage());
        txn.commit();

        assertThrows(IllegalStateException.class,
                () -> txn.write("A", 1000L));
    }

    @Test
    void shouldRejectCommitAfterCommit() {
        var txn = new Transaction(new InMemStorage());
        txn.commit();

        assertThrows(IllegalStateException.class, txn::commit);
    }

    @Test
    void shouldRejectRollbackAfterCommit() {
        var txn = new Transaction(new InMemStorage());
        txn.commit();

        assertThrows(IllegalStateException.class, txn::rollback);
    }

    @Test
    void shouldRejectReadAfterRollback() {
        var txn = new Transaction(new InMemStorage());
        txn.rollback();

        assertThrows(IllegalStateException.class, () -> txn.read("A"));
    }

    @Test
    void shouldRejectWriteAfterRollback() {
        var txn = new Transaction(new InMemStorage());
        txn.rollback();

        assertThrows(IllegalStateException.class,
                () -> txn.write("A", 1000L));
    }

    @Test
    void shouldRejectCommitAfterRollback() {
        var txn = new Transaction(new InMemStorage());
        txn.rollback();

        assertThrows(IllegalStateException.class, txn::commit);
    }

    @Test
    void shouldRejectRollbackAfterRollback() {
        var txn = new Transaction(new InMemStorage());
        txn.rollback();

        assertThrows(IllegalStateException.class, txn::rollback);
    }
}
