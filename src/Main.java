import domaine.Utilisateur;
import domaine.Portefeuille;
import depots.*;
import service.ServiceArgentMobile;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    private final DepotUtilisateurs depotUtilisateurs = new DepotUtilisateurs();
    private final DepotPortefeuilles depotPortefeuilles = new DepotPortefeuilles();
    private final DepotTransactions depotTransactions = new DepotTransactions();
    private final ServiceArgentMobile service = new ServiceArgentMobile(depotPortefeuilles, depotTransactions);

    public static void main(String[] args) {
        new Main().executer();
    }

    private void executer() {
        Scanner sc = new Scanner(System.in);
        boolean boucle = true;
        while (boucle) {
            afficherMenu();
            String choix = sc.nextLine().trim();

            if (choix.equals("1")) {
                creerUtilisateur(sc);
            } else if (choix.equals("2")) {
                listerUtilisateurs();
            } else if (choix.equals("3")) {
                creerPortefeuille(sc);
            } else if (choix.equals("4")) {
                effectuerDepot(sc);
            } else if (choix.equals("5")) {
                effectuerRetrait(sc);
            } else if (choix.equals("6")) {
                effectuerTransfert(sc);
            } else if (choix.equals("7")) {
                listerPortefeuilles(sc);
            } else if (choix.equals("8")) {
                listerTransactions();
            } else if (choix.equals("0")) {
                boucle = false;
            } else {
                System.out.println("Choix invalide");
            }
        }
        System.out.println("Au revoir.");
    }

    private void afficherMenu() {
        System.out.println("\n=== ATELIER4 - Argent Mobile ===");
        System.out.println("1. Créer utilisateur");
        System.out.println("2. Lister utilisateurs");
        System.out.println("3. Créer portefeuille");
        System.out.println("4. Dépôt");
        System.out.println("5. Retrait");
        System.out.println("6. Transfert");
        System.out.println("7. Lister portefeuilles d'un utilisateur");
        System.out.println("8. Lister transactions");
        System.out.println("0. Quitter");
        System.out.print("Votre choix: ");
    }

    private Long lireLong(Scanner sc, String message) {
        System.out.print(message);
        String saisie = sc.nextLine();
        if (!saisie.matches("\\d+")) {
            System.out.println("Entrée invalide (nombre attendu).");
            return null;
        }
        return Long.parseLong(saisie);
    }

    private BigDecimal lireMontant(Scanner sc, String message) {
        System.out.print(message);
        String saisie = sc.nextLine();
        if (!saisie.matches("\\d+(\\.\\d+)?")) {
            System.out.println("Montant invalide.");
            return null;
        }
        return new BigDecimal(saisie);
    }

    private void creerUtilisateur(Scanner sc) {
        System.out.print("Prénom: "); String prenom = sc.nextLine();
        System.out.print("Nom: "); String nom = sc.nextLine();
        System.out.print("Téléphone: "); String tel = sc.nextLine();
        Utilisateur u = depotUtilisateurs.creer(new Utilisateur(0, prenom, nom, tel));
        System.out.println("Créé: " + u);
    }

    private void listerUtilisateurs() {
        depotUtilisateurs.trouverTout().forEach(System.out::println);
    }

    private void creerPortefeuille(Scanner sc) {
        Long id = lireLong(sc, "ID utilisateur: ");
        if (id == null) return;
        System.out.print("Libellé: "); String libelle = sc.nextLine();
        Portefeuille p = service.creerPortefeuille(id, libelle);
        System.out.println("Portefeuille créé: " + p);
    }

    private void effectuerDepot(Scanner sc) {
        Long id = lireLong(sc, "ID portefeuille: ");
        if (id == null) return;
        BigDecimal montant = lireMontant(sc, "Montant: ");
        if (montant == null) return;
        Portefeuille p = service.depot(id, montant);
        System.out.println("Nouveau solde: " + p.getSolde());
    }

    private void effectuerRetrait(Scanner sc) {
        Long id = lireLong(sc, "ID portefeuille: ");
        if (id == null) return;
        BigDecimal montant = lireMontant(sc, "Montant: ");
        if (montant == null) return;
        Portefeuille p = service.retrait(id, montant);
        System.out.println("Nouveau solde: " + p.getSolde());
    }

    private void effectuerTransfert(Scanner sc) {
        Long source = lireLong(sc, "ID source: ");
        Long dest = lireLong(sc, "ID destination: ");
        if (source == null || dest == null) return;
        BigDecimal montant = lireMontant(sc, "Montant: ");
        if (montant == null) return;
        service.transfert(source, dest, montant);
        System.out.println("Transfert effectué.");
    }

    private void listerPortefeuilles(Scanner sc) {
        Long id = lireLong(sc, "ID utilisateur: ");
        if (id == null) return;
        depotPortefeuilles.trouverParUtilisateur(id).forEach(System.out::println);
    }

    private void listerTransactions() {
        depotTransactions.trouverTout().forEach(System.out::println);
    }
}
