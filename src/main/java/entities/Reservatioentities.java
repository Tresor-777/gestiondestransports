package entities;

public class Reservatioentities {
    private int id;
    private int datereservation;
    private String statut;
    private int ticketid;

    public Reservatioentities(int datereservation, String statut, int ticketid) {
        this.datereservation = datereservation;
        this.statut = statut;
        this.ticketid = ticketid;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getDatereservation() {
        return datereservation;
    }
    public void setDatereservation(int datereservation) {
        this.datereservation = datereservation;
    }
    public String getStatut() {
        return statut;
    }
    public void setStatut(String statut) {
        this.statut = statut;
    }
    public int getTicketid() {
        return ticketid;
    }
    public void setTicketid(int ticketid) {
        this.ticketid = ticketid;
    }


    
}
