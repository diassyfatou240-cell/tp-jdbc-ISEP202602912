package sn.isep.isepcash;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionComptes gestion = new GestionComptes();
        gestion.creerTable();

        Scanner sc = new Scanner(System.in);
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=== ISEP CASH ===");
            System.out.println("1. Ajouter compte");
            System.out.println("2. Lister comptes");
            System.out.println("3. Rechercher par numero");
            System.out.println("4. Mettre a jour solde");
            System.out.println("5. Supprimer compte");
            System.out.println("6. Transferer");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            if (choix == 1) {
                System.out.print("Numero : ");
                String numero = sc.nextLine();
                System.out.print("Titulaire : ");
                String titulaire = sc.nextLine();
                System.out.print("Solde : ");
                double solde = sc.nextDouble();
                sc.nextLine();
                gestion.ajouterCompte(new Compte(numero, titulaire, solde));
            } else if (choix == 2) {
                List<Compte> liste = gestion.listerComptes();
                for (Compte c : liste) {
                    System.out.println(c);
                }
            } else if (choix == 3) {
                System.out.print("Numero : ");
                String numero = sc.nextLine();
                Compte c = gestion.rechercherParNumero(numero);
                System.out.println(c != null ? c : "Introuvable");
            } else if (choix == 4) {
                System.out.print("Numero : ");
                String numero = sc.nextLine();
                System.out.print("Nouveau solde : ");
                double solde = sc.nextDouble();
                sc.nextLine();
                gestion.mettreAJourSolde(numero, solde);
            } else if (choix == 5) {
                System.out.print("Numero : ");
                String numero = sc.nextLine();
                gestion.supprimerCompte(numero);
            } else if (choix == 6) {
                System.out.print("Source : ");
                String src = sc.nextLine();
                System.out.print("Destination : ");
                String dst = sc.nextLine();
                System.out.print("Montant : ");
                double montant = sc.nextDouble();
                sc.nextLine();
                gestion.transferer(src, dst, montant);
            }
        }
        System.out.println("Au revoir !");
        sc.close();
        ConnexionBD.fermer();
    }
}