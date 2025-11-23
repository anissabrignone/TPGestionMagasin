/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionmagasin;

import java.util.Scanner;

public class GestionMagasin {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Création d'un magasin et de quelques produits
        Magasin magasin = new Magasin();
        magasin.ajouterProduit(new Produit(1, "Pomme", 1.20, 50));
        magasin.ajouterProduit(new Produit(2, "Banane", 0.90, 40));
        magasin.ajouterProduit(new Produit(3, "Pain", 1.50, 30));

        // Création d'un client (exemple simple)
        Client client = new Client(1, "Anissa", "anissa@example.com");

        // Création du panier
        Panier panier = new Panier();

        int choix;
        do {
            System.out.println("\n--- Menu Magasin ---");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Afficher le panier");
            System.out.println("4. Passer la commande");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Veuillez entrer un nombre.");
                scanner.next(); // on jette ce qui n'est pas un int
            }
            choix = scanner.nextInt();
            scanner.nextLine(); // consommer le retour à la ligne

            switch (choix) {
                case 1:
                    magasin.afficherProduitsDisponibles();
                    break;

                case 2:
                    System.out.print("Entrez le nom du produit à ajouter : ");
                    String nomProduit = scanner.nextLine();

                    Produit produitTrouve = magasin.trouverProduitParNom(nomProduit);
                    if (produitTrouve == null) {
                        System.out.println("Produit non trouvé.");
                    } else {
                        System.out.print("Quantité désirée : ");
                        int qte;
                        while (!scanner.hasNextInt()) {
                            System.out.println("Veuillez entrer un nombre.");
                            scanner.next();
                        }
                        qte = scanner.nextInt();
                        scanner.nextLine();

                        if (qte <= 0) {
                            System.out.println("Quantité invalide.");
                        } else if (qte > produitTrouve.getQuantite()) {
                            System.out.println("Stock insuffisant. Stock disponible : " + produitTrouve.getQuantite());
                        } else {
                            // Produit pour le panier avec la quantité choisie
                            Produit produitPanier = new Produit(
                                    produitTrouve.getId(),
                                    produitTrouve.getNom(),
                                    produitTrouve.getPrix(),
                                    qte
                            );
                            panier.ajouterProduit(produitPanier);

                            // On diminue le stock dans le magasin
                            produitTrouve.setQuantite(produitTrouve.getQuantite() - qte);

                            System.out.println("Produit ajouté au panier !");
                        }
                    }
                    break;

                case 3:
                    panier.afficherPanier();
                    break;

                case 4:
                    if (panier.getProduits().isEmpty()) {
                        System.out.println("Impossible de passer une commande : le panier est vide.");
                    } else {
                        // Id de commande fixé à 1 pour l'exercice
                        Commande commande = new Commande(1, client, panier);
                        commande.afficherDetailsCommande();
                    }
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide, veuillez réessayer.");
                    break;
            }

        } while (choix != 5);

        scanner.close();
    }
}
