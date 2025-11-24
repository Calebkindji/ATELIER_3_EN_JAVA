package domaine;

import java.math.BigDecimal;

public abstract class Compte {
    private final long id;
    private final long utilisateurId;
    private BigDecimal solde;

    protected Compte(long id, long utilisateurId, BigDecimal soldeInitial) {
        if (soldeInitial == null || soldeInitial.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Solde initial doit être >= 0");
        this.id = id;
        this.utilisateurId = utilisateurId;
        this.solde = soldeInitial;
    }

    public long getId() { return id; }
    public long getUtilisateurId() { return utilisateurId; }
    public BigDecimal getSolde() { return solde; }

    protected void crediter(BigDecimal montant) {
        verifierMontant(montant);
        solde = solde.add(montant);
    }

    protected void debiter(BigDecimal montant) {
        verifierMontant(montant);
        if (solde.compareTo(montant) < 0) throw new IllegalStateException("Fonds insuffisants");
        solde = solde.subtract(montant);
    }

    private void verifierMontant(BigDecimal montant) {
        if (montant == null || montant.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Montant doit être > 0");
    }

    public abstract String getType();

    @Override
    public String toString() {
        return getType() + "{id=" + id + ", utilisateurId=" + utilisateurId + ", solde=" + solde + "}";
    }
}
