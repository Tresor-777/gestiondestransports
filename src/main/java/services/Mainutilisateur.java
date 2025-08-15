package services;
import repository.Utilisateurrepository;
import java.util.Scanner;
public class Mainutilisateur {
    public static void main(String[] args) {
        Utilisateurrepository utilisateurRepo = new Utilisateurrepository();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenue dans le gestionnaire d'utilisateurs !");
        System.out.print("Veuillez entrer l'id de l'utilisateur : ");
        int id = scanner.nextInt();
        System.out.print("Veuillez entrer le nom de l'utilisateur : ");
        String nom = scanner.next();
        System.out.print("Veuillez entrer le prénom de l'utilisateur : ");
        String prenom = scanner.next();
        System.out.print("Veuillez entrer l'email de l'utilisateur : ");
        String email = scanner.next();
        System.out.print("Veuillez entrer le téléphone de l'utilisateur : ");
        String telephone = scanner.next();
        System.out.print("Veuillez entrer le mot de passe de l'utilisateur : ");
        String motDePasse = scanner.next();

        utilisateurRepo.ajouterUtilisateur(id, nom, prenom, email, telephone, motDePasse);
    }
    
}
