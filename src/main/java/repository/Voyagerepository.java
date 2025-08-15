package repository;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Connection;


public class Voyagerepository {
    private Connection connection;
    private java.sql.Statement statement;
    private java.sql.PreparedStatement preparedStatement;
    private String sql;

       //methodes pour les opérations CRUD sur les voyages
    public Voyagerepository() {
        // Initialiser la connexion, le statement et le preparedStatement si nécessaire
        try {
            this.connection = DataBase.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // methodes pour ajouter, modifier, supprimer et récupérer des voyages
    
    // methode pour ajouter un voyage
    public void ajouterVoyage(int id, String destination, Time heureDepart, Time heureArrivee, double prix, int placeDisponible) {
        try {
            String sql = "INSERT INTO voyages (id, destination, heureDepart, heureArrivee, prix, placeDisponible) VALUES (?, ?, ?, ?, ?, ?)";
            this.preparedStatement = this.connection.prepareStatement(sql);
            this.preparedStatement.setInt(1, id);
            this.preparedStatement.setString(2, destination);
            this.preparedStatement.setTime(3, heureDepart);
            this.preparedStatement.setTime(4, heureArrivee);
            this.preparedStatement.setDouble(5, prix);
            this.preparedStatement.setInt(6, placeDisponible);
            this.preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
            // methode pour modifier un voyage
    public void modifierVoyage(int id, String destination, Time heureDepart, Time heureArrivee, double prix, int placeDisponible) {
        try {
            String sql = "UPDATE voyages SET destination = ?, heureDepart = ?, heureArrivee = ?, prix = ?, placeDisponible = ? WHERE id = ?";
            this.preparedStatement = this.connection.prepareStatement(sql);
            this.preparedStatement.setString(1, destination);
            this.preparedStatement.setTime(2, heureDepart);
            this.preparedStatement.setTime(3, heureArrivee);
            this.preparedStatement.setDouble(4, prix);
            this.preparedStatement.setInt(5, placeDisponible);
            this.preparedStatement.setInt(6, id);
            this.preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // methode pour supprimer un voyage
    public void supprimerVoyage(int id ) {
        try {
            String sql = "DELETE FROM voyages WHERE id = ?";
            this.preparedStatement = this.connection.prepareStatement(sql);
            this.preparedStatement.setInt(1, id);
            this.preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
