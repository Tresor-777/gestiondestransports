package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Utilisateurrepository {
    private Connection connection;
    private PreparedStatement preparedStatement;
    private String sql;

    public Utilisateurrepository() {
        try {
            this.connection = DataBase.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // méthode pour ajouter un utilisateur
    public void ajouterUtilisateur(int id, String nom, String prenom, String email, String telephone, String motDePasse) {
        try {
            sql = "INSERT INTO utilisateurs (id, nom, prenom, email, telephone, motDePasse) VALUES (?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            preparedStatement.setString(2, nom);
            preparedStatement.setString(3, prenom);
            preparedStatement.setString(4, email);
            preparedStatement.setString(5, telephone);
            preparedStatement.setString(6, motDePasse);
            preparedStatement.executeUpdate();
            System.out.println("Utilisateur ajouté avec succès.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // méthode pour modifier un utilisateur
    public void modifierUtilisateur(int id, String nom, String prenom, String email, String telephone, String motDePasse) {
        try {
            sql = "UPDATE utilisateurs SET nom = ?, prenom = ?, email = ?, telephone = ?, motDePasse = ? WHERE id = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nom);
            preparedStatement.setString(2, prenom);
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, telephone);
            preparedStatement.setString(5, motDePasse);
            preparedStatement.setInt(6, id);
            preparedStatement.executeUpdate();
            System.out.println("Utilisateur modifié avec succès.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
