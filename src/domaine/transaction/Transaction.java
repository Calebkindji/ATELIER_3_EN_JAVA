package domaine.transaction;

import domaine.Portefeuille;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.function.Function;
import java.util.function.BiConsumer;

public abstract class Transaction {
    private final long id;
    private final LocalDateTime date;
    private final BigDecimal montant;

    protected Transaction(long id, BigDecimal montant) {
        if (montant == null || montant.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Montant doit être > 0");
        this.id = id;
        this.montant = montant;
        this.date = LocalDateTime.now();
    }

    public long getId() { return id; }
    public LocalDateTime getDate() { return date; }
    public BigDecimal getMontant() { return montant; }

    public abstract String getType();
    public abstract void appliquer(TransactionContexte ctx);

    @Override
    public String toString() {
        return getType() + "{id=" + id + ", montant=" + montant + ", date=" + date + "}";
    }

    public static class TransactionContexte {
        public final Function<Long, Portefeuille> portefeuilleParId;
        public final BiConsumer<Long, Portefeuille> sauvegarderPortefeuille;

        public TransactionContexte(Function<Long, Portefeuille> portefeuilleParId,
                                   BiConsumer<Long, Portefeuille> sauvegarderPortefeuille) {
            this.portefeuilleParId = portefeuilleParId;
            this.sauvegarderPortefeuille = sauvegarderPortefeuille;
        }
    }
}
