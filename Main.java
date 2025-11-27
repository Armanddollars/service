import modele.Compte;
import service.GestionCompte;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        GestionCompte app = new GestionCompte();
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n1. Créer  2. Liste  3. Modifier  4. Supprimer  5. Envoyer  6. Quitter");
            int choix = sc.nextInt();

            if(choix == 1) {
                System.out.print("Numéro : ");
                String num = sc.next();
                System.out.print("Nom : ");
                String nom = sc.next();
                app.creer(new Compte(num, nom, 0));
            }

            if(choix == 2) app.afficher();

            if(choix == 3) {
                System.out.print("Numéro : ");
                String n = sc.next();
                System.out.print("Nouveau nom : ");
                String nom = sc.next();
                app.modifier(n, nom);
            }

            if(choix == 4) {
                System.out.print("Numéro : ");
                app.supprimer(sc.next());
            }

            if(choix == 5) {
                System.out.print("Expéditeur : ");
                String e = sc.next();
                System.out.print("Destinataire : ");
                String d = sc.next();
                System.out.print("Montant : ");
                double m = sc.nextDouble();
                app.envoyerArgent(e, d, m);
            }

            if(choix == 6) break;
        }
    }
}
