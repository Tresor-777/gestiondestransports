
package services;

import repository.Reservationrepository;
import java.sql.Date;
import java.util.Scanner;

public class Mainreservation {
    public static void main(String[] args) {
        Reservationrepository repo = new Reservationrepository();
        Scanner sc = new Scanner(System.in);

        System.out.println("Gestion des réservations");
        System.out.print("Id réservation : ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Date (yyyy-mm-dd) : ");
        Date date = Date.valueOf(sc.nextLine());
        System.out.print("Statut : ");
        String statut = sc.nextLine();
        System.out.print("Id ticket : ");
        int ticketid = sc.nextInt();

        repo.reserverPlace(id, date, statut, ticketid);
        sc.close();
    }
}
