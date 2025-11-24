package domaine.transaction;

import domaine.Portefeuille;
import java.math.BigDecimal;

public class Transfert extends Transaction {
    private final long sourceId;
    private final long destinationId;

    public Transfert(long id, long sourceId, long destinationId, BigDecimal montant) {
        super(id, montant);
        if (sourceId == destinationId)
            throw new IllegalArgumentException("Impossible de transférer vers le même portefeuille");
        this.sourceId = sourceId;
        this.destinationId = destinationId;
    }

    @Override
    public String getType() { return "Transfert"; }

    @Override
    public void appliquer(TransactionContexte ctx) {
        Portefeuille source = ctx.portefeuilleParId.apply(sourceId);
        Portefeuille dest = ctx.portefeuilleParId.apply(destinationId);
        if (source == null || dest == null)
            throw new IllegalArgumentException("Portefeuille(s) introuvable(s)");
        source.retrait(getMontant());
        dest.depot(getMontant());
        ctx.sauvegarderPortefeuille.accept(sourceId, source);
        ctx.sauvegarderPortefeuille.accept(destinationId, dest);
    }

    @Override
    public String toString() {
        return super.toString() + " -> de=" + sourceId + " vers=" + destinationId;
    }
}
