package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class GestionComptes {
    private Connection connexion;

    public GestionComptes() {
        connexion = ConnexionBD.getConnexion();
    }

    // Partie 2 : Creer table compte (sans S)
    public void creerTable() {
        try {
            Statement st = connexion.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS compte ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "numero VARCHAR(20) UNIQUE NOT NULL, "
                    + "titulaire VARCHAR(100) NOT NULL, "
                    + "solde DOUBLE NOT NULL)";
            st.execute(sql);
            System.out.println("Table compte creee !");
            st.close();
        } catch (Exception e) {
            System.out.println("Erreur creerTable : " + e.getMessage());
        }
    }

    // Partie 3 : Ajouter - avec Statement uniquement
    public void ajouterCompte(Compte c) {
        try {
            Statement st = connexion.createStatement();
            String sql = "INSERT INTO compte (numero, titulaire, solde) VALUES ('"
                    + c.getNumero() + "', '" + c.getTitulaire() + "', " + c.getSolde() + ")";
            st.executeUpdate(sql);
            System.out.println("Compte ajoute : " + c.getNumero());
            st.close();
        } catch (Exception e) {
            System.out.println("Erreur ajouter : " + e.getMessage());
        }
    }

    // Partie 4 : Lister
    public List<Compte> listerComptes() {
        List<Compte> liste = new ArrayList<>();
        try {
            Statement st = connexion.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM compte");
            while (rs.next()) {
                liste.add(new Compte(rs.getInt("id"), rs.getString("numero"), rs.getString("titulaire"), rs.getDouble("solde")));
            }
            rs.close();
            st.close();
        } catch (Exception e) {
            System.out.println("Erreur lister : " + e.getMessage());
        }
        return liste;
    }

    // Partie 4 : Rechercher
    public Compte rechercherParNumero(String numero) {
        try {
            Statement st = connexion.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM compte WHERE numero = '" + numero + "'");
            if (rs.next()) {
                Compte c = new Compte(rs.getInt("id"), rs.getString("numero"), rs.getString("titulaire"), rs.getDouble("solde"));
                rs.close();
                st.close();
                return c;
            }
            rs.close();
            st.close();
        } catch (Exception e) {
            System.out.println("Erreur rechercher : " + e.getMessage());
        }
        return null;
    }

    // Partie 5 : Mettre a jour solde
    public void mettreAJourSolde(String numero, double nouveauSolde) {
        try {
            Statement st = connexion.createStatement();
            String sql = "UPDATE compte SET solde = " + nouveauSolde + " WHERE numero = '" + numero + "'";
            int lignes = st.executeUpdate(sql);
            System.out.println("Lignes modifiees : " + lignes);
            st.close();
        } catch (Exception e) {
            System.out.println("Erreur update : " + e.getMessage());
        }
    }

    // Partie 5 : Supprimer
    public void supprimerCompte(String numero) {
        try {
            Statement st = connexion.createStatement();
            String sql = "DELETE FROM compte WHERE numero = '" + numero + "'";
            int lignes = st.executeUpdate(sql);
            System.out.println("Lignes supprimees : " + lignes);
            st.close();
        } catch (Exception e) {
            System.out.println("Erreur supprimer : " + e.getMessage());
        }
    }

    // Partie 6 : Transfert avec transaction
    public void transferer(String numeroSource, String numeroDest, double montant) {
        try {
            connexion.setAutoCommit(false);
            Statement st = connexion.createStatement();

            Compte source = rechercherParNumero(numeroSource);
            Compte dest = rechercherParNumero(numeroDest);

            if (source == null || dest == null) {
                System.out.println("Compte introuvable, annulation");
                connexion.rollback();
                return;
            }
            if (source.getSolde() < montant) {
                System.out.println("Solde insuffisant, annulation");
                connexion.rollback();
                return;
            }

            st.executeUpdate("UPDATE compte SET solde = " + (source.getSolde() - montant) + " WHERE numero = '" + numeroSource + "'");
            st.executeUpdate("UPDATE compte SET solde = " + (dest.getSolde() + montant) + " WHERE numero = '" + numeroDest + "'");

            connexion.commit();
            System.out.println("Transfert reussi : " + montant);
            st.close();
        } catch (Exception e) {
            try { connexion.rollback(); } catch (Exception ex) {}
            System.out.println("Erreur transfert, rollback : " + e.getMessage());
        } finally {
            try { connexion.setAutoCommit(true); } catch (Exception ex) {}
        }
    }
}