package domaine.transaction;

import domaine.Portefeuille;
import java.math.BigDecimal;

public class Depot extends Transaction {
    private final long portefeuilleId;

    public Depot(long id, long portefeuilleId, BigDecimal montant) {
        super(id, montant);
        this.portefeuilleId = portefeuilleId;
    }

    @Override
    public String getType() { return "Depot"; }

    @Override
    public void appliquer(TransactionContexte ctx) {
        Portefeuille p = ctx.portefeuilleParId.apply(portefeuilleId);
        if (p == null) throw new IllegalArgumentException("Portefeuille introuvable: " + portefeuilleId);
        p.depot(getMontant());
        ctx.sauvegarderPortefeuille.accept(portefeuilleId, p);
    }
}
