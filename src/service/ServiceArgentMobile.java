package service;

import domaine.Portefeuille;
import domaine.transaction.*;
import depots.DepotTransactions;
import depots.DepotPortefeuilles;

import java.math.BigDecimal;

public class ServiceArgentMobile {
    private final DepotPortefeuilles depotPortefeuilles;
    private final DepotTransactions depotTransactions;

    public ServiceArgentMobile(DepotPortefeuilles depotPortefeuilles, DepotTransactions depotTransactions) {
        this.depotPortefeuilles = depotPortefeuilles;
        this.depotTransactions = depotTransactions;
    }

    public Portefeuille creerPortefeuille(long utilisateurId, String libelle) {
        return depotPortefeuilles.creer(new Portefeuille(0, utilisateurId, libelle));
    }

    public Portefeuille depot(long portefeuilleId, BigDecimal montant) {
        Depot d = new Depot(depotTransactions.prochainId(), portefeuilleId, montant);
        d.appliquer(new Transaction.TransactionContexte(depotPortefeuilles::trouverParIdOrNull, depotPortefeuilles::sauvegarder));
        depotTransactions.ajouter(d);
        return depotPortefeuilles.trouverParId(portefeuilleId).orElseThrow();
    }

    public Portefeuille retrait(long portefeuilleId, BigDecimal montant) {
        Retrait r = new Retrait(depotTransactions.prochainId(), portefeuilleId, montant);
        r.appliquer(new Transaction.TransactionContexte(depotPortefeuilles::trouverParIdOrNull, depotPortefeuilles::sauvegarder));
        depotTransactions.ajouter(r);
        return depotPortefeuilles.trouverParId(portefeuilleId).orElseThrow();
    }

    public void transfert(long sourceId, long destId, BigDecimal montant) {
        Transfert t = new Transfert(depotTransactions.prochainId(), sourceId, destId, montant);
        t.appliquer(new Transaction.TransactionContexte(depotPortefeuilles::trouverParIdOrNull, depotPortefeuilles::sauvegarder));
        depotTransactions.ajouter(t);
    }
}
