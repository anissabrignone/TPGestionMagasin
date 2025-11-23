package gestionmagasin;

import java.util.ArrayList;
import java.util.List;

public class Panier {
    private List<Produit> produits;

    public Panier() {
        this.produits = new ArrayList<>();
    }

    // Ajouter un produit au panier
    public void ajouterProduit(Produit produit) {
        produits.add(produit);
    }

    // Supprimer un produit du panier
    public void supprimerProduit(Produit produit) {
        produits.remove(produit);
    }

    // Afficher le contenu du panier
    public void afficherPanier() {
        if (produits.isEmpty()) {
            System.out.println("Le panier est vide.");
        } else {
            System.out.println("---- Contenu du panier ----");
            for (Produit p : produits) {
                p.afficherDetails();
                System.out.println();
            }
            System.out.println("Total du panier : " + calculerTotal() + " €");
        }
    }

    // Calculer le montant total du panier
    public double calculerTotal() {
        double total = 0;
        for (Produit p : produits) {
            total += p.getPrix() * p.getQuantite();
        }
        return total;
    }

    // Getter pour que Commande puisse récupérer les produits
    public List<Produit> getProduits() {
        return produits;
    }
}
