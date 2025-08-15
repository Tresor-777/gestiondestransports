package services;

import repository.Voyagerepository;

import java.sql.Time;
import java.util.Scanner;
public class Mainvoyage {
    public static void main(String[] args) {
        Voyagerepository voyageRepo = new Voyagerepository();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenue dans le gestionnaire de voyages !");
        System.out.print("Veuillez entrer l'id du voyage : ");
        int id = scanner.nextInt();
        System.out.print("Veuillez entrer la destination du voyage : ");
        String destination = scanner.next();
        System.out.print("Veuillez entrer l'heure de départ (HH:mm) : ");
        Time heureDepart = Time.valueOf(scanner.next());
        System.out.print("Veuillez entrer l'heure d'arrivée (HH:mm) : ");
        Time heureArrivee = Time.valueOf(scanner.next());
        System.out.print("Veuillez entrer le prix du voyage : ");
        double prix = scanner.nextDouble();
        System.out.print("Veuillez entrer le nombre de places disponibles : ");
        int placeDisponible = scanner.nextInt();

        voyageRepo.ajouterVoyage(id, destination, heureDepart, heureArrivee, prix, placeDisponible);
    }
}
