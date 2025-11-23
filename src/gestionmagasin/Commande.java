package gestionmagasin;

import java.util.ArrayList;
import java.util.List;

public class Commande {
    private int idCommande;
    private Client client;
    private List<Produit> produitsCommandes;
    private double total;

    public Commande(int idCommande, Client client, Panier panier) {
        this.idCommande = idCommande;
        this.client = client;
        // on copie le contenu du panier
        this.produitsCommandes = new ArrayList<>(panier.getProduits());
        this.total = panier.calculerTotal();
    }

    // Getters
    public int getIdCommande() {
        return idCommande;
    }

    public Client getClient() {
        return client;
    }

    public List<Produit> getProduitsCommandes() {
        return produitsCommandes;
    }

    public double getTotal() {
        return total;
    }

    public void afficherDetailsCommande() {
        System.out.println("==== Détails de la commande ====");
        System.out.println("Numéro de commande : " + idCommande);
        System.out.println("Client :");
        client.afficherDetails();
        System.out.println("Produits commandés :");
        for (Produit p : produitsCommandes) {
            p.afficherDetails();
        }
        System.out.println("Total à payer : " + total + " €");
    }
}
