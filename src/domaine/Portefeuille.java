package domaine;

import java.math.BigDecimal;

public class Portefeuille extends Compte {
    private String libelle;

    public Portefeuille(long id, long utilisateurId, String libelle) {
        super(id, utilisateurId, BigDecimal.ZERO);
        this.libelle = libelle;
    }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    @Override
    public String getType() { return "Portefeuille"; }

    public void depot(BigDecimal montant) { super.crediter(montant); }
    public void retrait(BigDecimal montant) { super.debiter(montant); }
}
