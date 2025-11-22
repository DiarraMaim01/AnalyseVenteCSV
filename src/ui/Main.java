package ui;

import model.Vente;
import service.AnalyseVenteService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Vente> ventes = new ArrayList<>();
        ventes.add(new Vente("Savon", 10, 500));
        ventes.add(new Vente("Gel", 5, 800));
        ventes.add(new Vente("Shampoing", 20, 1200));
        ventes.add(new Vente("Crème", 8, 1000));

        System.out.println("=== Liste des ventes ===");
        for (Vente v : ventes) {
            System.out.println(v);
        }
        
        AnalyseVenteService service = new AnalyseVenteService();

        double total = service.calculerTotal(ventes);
        double moyennePrix = service.calculerMoyennePrix(ventes);
        Vente top = service.trouverTopProduit(ventes);

        System.out.println("\n=== Statistiques ===");
        System.out.println("Total ventes : " + total + " FCFA");
        System.out.println("Prix moyen   : " + moyennePrix + " FCFA");
        if (top != null) {
            System.out.println("Top produit  : " + top.getProduit() +
                    " (" + top.getQuantite() + " ventes)");
        }

        // 3. Trier par quantite (croissant)
        ventes.sort(Comparator.comparing(Vente::getQuantite));
        System.out.println("\n=== Tri par quantité (croissant) ===");
        for (Vente v : ventes) {
            System.out.println(v);
        }

        // 4. Trier par prix unitaire (décroissant)
        ventes.sort(Comparator.comparing(Vente::getPrixUnitaire).reversed());
        System.out.println("\n=== Tri par prix unitaire (décroissant) ===");
        for (Vente v : ventes) {
            System.out.println(v);
        }
    }
}
