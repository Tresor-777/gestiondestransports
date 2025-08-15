package entities;

public class Ticketentities {
    private int id;
    private int numeroTicket;
    private int dateEmission;
    private int prix;
    private int voyageId;
    private int utilisateurId;

    public Ticketentities(int numeroTicket, int dateEmission, int prix, int voyageId, int utilisateurId) {
        this.numeroTicket = numeroTicket;
        this.dateEmission = dateEmission;
        this.prix = prix;
        this.voyageId = voyageId;
        this.utilisateurId = utilisateurId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumeroTicket() {
        return numeroTicket;
    }

    public void setNumeroTicket(int numeroTicket) {
        this.numeroTicket = numeroTicket;
    }

    public int getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(int dateEmission) {
        this.dateEmission = dateEmission;
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public int getVoyageId() {
        return voyageId;
    }

    public void setVoyageId(int voyageId) {
        this.voyageId = voyageId;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }
}
