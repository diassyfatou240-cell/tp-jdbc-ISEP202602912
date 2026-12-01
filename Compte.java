package sn.isep.isepcash;

public class Compte {
    private int id;
    private String numero;
    private String titulaire;
    private double solde;

    public Compte(int id, String numero, String titulaire, double solde) {
        this.id = id;
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public Compte(String numero, String titulaire, double solde) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public int getId() { return id; }
    public String getNumero() { return numero; }
    public String getTitulaire() { return titulaire; }
    public double getSolde() { return solde; }

    public void setId(int id) { this.id = id; }
    public void setNumero(String numero) { this.numero = numero; }
    public void setTitulaire(String titulaire) { this.titulaire = titulaire; }
    public void setSolde(double solde) { this.solde = solde; }

    @Override
    public String toString() {
        return "Compte{id=" + id + ", numero='" + numero + "', titulaire='" + titulaire + "', solde=" + solde + "}";
    }
}