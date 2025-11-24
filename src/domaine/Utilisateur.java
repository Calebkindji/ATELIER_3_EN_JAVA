package domaine;

public class Utilisateur {
    private final long id;
    private String prenom;
    private String nom;
    private String telephone;

    public Utilisateur(long id, String prenom, String nom, String telephone) {
        this.id = id;
        this.prenom = prenom;
        this.nom = nom;
        this.telephone = telephone;
    }

    public long getId() { return id; }
    public String getPrenom() { return prenom; }
    public String getNom() { return nom; }
    public String getTelephone() { return telephone; }

    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setNom(String nom) { this.nom = nom; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    @Override
    public String toString() {
        return "Utilisateur{id=" + id + ", nom=" + prenom + " " + nom + ", tel=" + telephone + "}";
    }
}
