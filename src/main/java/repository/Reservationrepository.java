package repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class Reservationrepository {
    private Connection connection;
    private PreparedStatement preparedStatement;
    private String sql;

    public Reservationrepository() {
        try {
            this.connection = DataBase.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Méthode pour réserver une place
    public void reserverPlace(int id, Date dateReservation, String statut, int ticketid) {
        try {
            sql = "INSERT INTO reservations (id, dateReservation, statut, ticketid) VALUES (?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            preparedStatement.setDate(2, dateReservation);
            preparedStatement.setString(3, statut);
            preparedStatement.setInt(4, ticketid);
            preparedStatement.executeUpdate();
            System.out.println("Réservation effectuée avec succès.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Méthode pour annuler une réservation
    public void annulerPlace(int id) {
        try {
            sql = "DELETE FROM reservations WHERE id = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
            System.out.println("Réservation annulée avec succès.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // (Exemple) Méthode pour lister les réservations - à implémenter plus tard
    public List<?> listerReservations() {
        // TODO : implémenter la récupération des données
        return null;
    }
}
