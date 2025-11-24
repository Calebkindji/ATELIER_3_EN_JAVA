package domaine.transaction;

import domaine.Portefeuille;
import java.math.BigDecimal;

public class Retrait extends Transaction {
    private final long portefeuilleId;

    public Retrait(long id, long portefeuilleId, BigDecimal montant) {
        super(id, montant);
        this.portefeuilleId = portefeuilleId;
    }

    @Override
    public String getType() { return "Retrait"; }

    @Override
    public void appliquer(TransactionContexte ctx) {
        Portefeuille p = ctx.portefeuilleParId.apply(portefeuilleId);
        if (p == null) throw new IllegalArgumentException("Portefeuille introuvable: " + portefeuilleId);
        p.retrait(getMontant());
        ctx.sauvegarderPortefeuille.accept(portefeuilleId, p);
    }

    @Override
    public String toString() {
        return super.toString() + " -> portefeuilleId=" + portefeuilleId;
    }
}
