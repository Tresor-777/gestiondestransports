package entities;

import java.sql.Date;
import java.sql.Time;

public class Voyageentities {
    private int id;
    private String destination;
    private Time heureDepart;
    private Time heureArrivee;
    private int prix;
    private int placeDisponible;

    public Voyageentities(String destination, Time heureDepart, Time heureArrivee, int prix, int placeDisponible) {
        this.destination = destination;
        this.heureDepart = heureDepart;
        this.heureArrivee = heureArrivee;
        this.prix = prix;
        this.placeDisponible = placeDisponible;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Time getHeureDepart() {
        return heureDepart;
    }

    public void setHeureDepart(Time heureDepart) {
        this.heureDepart = heureDepart;
    }

    public Time getHeureArrivee() {
        return heureArrivee;
    }

    public void setHeureArrivee(Time heureArrivee) {
        this.heureArrivee = heureArrivee;
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public int getPlaceDisponible() {
        return placeDisponible;
    }

    public void setPlaceDisponible(int placeDisponible) {
        this.placeDisponible = placeDisponible;
    }
}
