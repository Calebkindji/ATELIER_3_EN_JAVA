package depots;

import domaine.Portefeuille;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class DepotPortefeuilles {
    private final Map<Long, Portefeuille> portefeuilles = new HashMap<>();
    private final AtomicLong seq = new AtomicLong(100);

    public Portefeuille creer(Portefeuille entite) {
        Portefeuille p = new Portefeuille(seq.getAndIncrement(), entite.getUtilisateurId(), entite.getLibelle());
        portefeuilles.put(p.getId(), p);
        return p;
    }

    public Optional<Portefeuille> trouverParId(Long id) {
        return Optional.ofNullable(portefeuilles.get(id));
    }

    public Portefeuille trouverParIdOrNull(Long id) {
        return portefeuilles.get(id);
    }

    public List<Portefeuille> trouverTout() {
        return new ArrayList<>(portefeuilles.values());
    }

    public List<Portefeuille> trouverParUtilisateur(long utilisateurId) {
        List<Portefeuille> res = new ArrayList<>();
        for (Portefeuille p : portefeuilles.values())
            if (p.getUtilisateurId() == utilisateurId) res.add(p);
        return res;
    }

    public Portefeuille sauvegarder(Long id, Portefeuille p) {
        portefeuilles.put(id, p);
        return p;
    }
}
