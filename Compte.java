package modele;

public class Compte {
    private String numero;
    private String nom;
    private double solde;

    public Compte(String numero, String nom, double solde) {
        this.numero = numero;
        this.nom = nom;
        this.solde = solde;
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }

    @Override
    public String toString() {
        return numero + " - " + nom + " - Solde : " + solde;
    }
}
