package depots;

import domaine.transaction.Transaction;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class DepotTransactions {
    private final List<Transaction> transactions = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1000);

    public long prochainId() { return seq.getAndIncrement(); }

    public void ajouter(Transaction t) { transactions.add(t); }

    public List<Transaction> trouverTout() { return Collections.unmodifiableList(transactions); }
}
