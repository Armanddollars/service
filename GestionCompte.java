package service;

import modele.Compte;

import java.util.ArrayList;

public class GestionCompte {

    private ArrayList<Compte> comptes;

    public GestionCompte() {
        comptes = SauvegardeJson.charger();
    }

    public void creer(Compte c) {
        comptes.add(c);
        SauvegardeJson.sauver(comptes);
    }

    public void afficher() {
        for(Compte c : comptes) {
            System.out.println(c);
        }
    }

    public void modifier(String numero, String nouveauNom) {
        for(Compte c : comptes) {
            if(c.getNumero().equals(numero)) {
                c.setNom(nouveauNom);
                SauvegardeJson.sauver(comptes);
            }
        }
    }

    public void supprimer(String numero) {
        comptes.removeIf(c -> c.getNumero().equals(numero));
        SauvegardeJson.sauver(comptes);
    }

    public void envoyerArgent(String expediteur, String destinataire, double montant) {

        Compte c1 = null;
        Compte c2 = null;

        for(Compte c : comptes) {
            if(c.getNumero().equals(expediteur)) c1 = c;
            if(c.getNumero().equals(destinataire)) c2 = c;
        }

        if(c1 == null || c2 == null) {
            System.out.println("Compte introuvable !");
            return;
        }

        if(montant > c1.getSolde()) {
            System.out.println("Solde insuffisant !");
            return;
        }

        c1.setSolde(c1.getSolde() - montant);
        c2.setSolde(c2.getSolde() + montant);

        SauvegardeJson.sauver(comptes);

        System.out.println("Transfert effectué !");
    }
}
