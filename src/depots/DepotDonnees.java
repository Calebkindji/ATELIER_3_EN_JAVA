package depots;

import java.util.List;
import java.util.Optional;

public interface DepotDonnees<T, ID> {
    T creer(T entite);
    Optional<T> trouverParId(ID id);
    List<T> trouverTout();
    T modifier(ID id, T entite);
    boolean supprimer(ID id);
}
