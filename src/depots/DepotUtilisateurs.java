package depots;

import domaine.Utilisateur;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class DepotUtilisateurs {
    private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1);

    public Utilisateur creer(Utilisateur entite) {
        Utilisateur u = new Utilisateur(seq.getAndIncrement(), entite.getPrenom(), entite.getNom(), entite.getTelephone());
        utilisateurs.add(u);
        return u;
    }

    public Optional<Utilisateur> trouverParId(Long id) {
        return utilisateurs.stream().filter(u -> u.getId() == id).findFirst();
    }

    public List<Utilisateur> trouverTout() { return Collections.unmodifiableList(utilisateurs); }
}
