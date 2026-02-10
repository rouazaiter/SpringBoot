package tn.esprit.tpfoyer.entities;
import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Reservation {

    @Id
    private String idReservation;

    @Temporal(TemporalType.DATE)
    private Date anneeUniversitaire;

    private Boolean estValide;

    // Relation Many-to-One avec Etudiant (plusieurs réservations pour un étudiant)
    @ManyToOne
    private Etudiant etudiant;

    // Relation Many-to-One avec Chambre (plusieurs réservations pour une chambre)
    @ManyToOne
    private Chambre chambre;

    // Constructeurs
    public Reservation() {
    }

    public Reservation(String idReservation, Date anneeUniversitaire, Boolean estValide) {
        this.idReservation = idReservation;
        this.anneeUniversitaire = anneeUniversitaire;
        this.estValide = estValide;
    }

    // Getters et Setters
    public String getIdReservation() {
        return idReservation;
    }

    public void setIdReservation(String idReservation) {
        this.idReservation = idReservation;
    }

    public Date getAnneeUniversitaire() {
        return anneeUniversitaire;
    }

    public void setAnneeUniversitaire(Date anneeUniversitaire) {
        this.anneeUniversitaire = anneeUniversitaire;
    }

    public Boolean getEstValide() {
        return estValide;
    }

    public void setEstValide(Boolean estValide) {
        this.estValide = estValide;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Chambre getChambre() {
        return chambre;
    }

    public void setChambre(Chambre chambre) {
        this.chambre = chambre;
    }
}