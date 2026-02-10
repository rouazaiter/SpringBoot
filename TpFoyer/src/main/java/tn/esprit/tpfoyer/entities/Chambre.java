package tn.esprit.tpfoyer.entities;
import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChambre;

    private Long numeroChambre;

    @Enumerated(EnumType.STRING)
    private TypeChambre typeC;

    // Relation Many-to-One avec Bloc (plusieurs chambres appartiennent à un bloc)
    @ManyToOne
    private Bloc bloc;

    // Relation One-to-Many avec Reservation (une chambre peut avoir plusieurs réservations)
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "chambre")
    private Set<Reservation> reservations;

    // Constructeurs
    public Chambre() {
    }

    public Chambre(Long numeroChambre, TypeChambre typeC) {
        this.numeroChambre = numeroChambre;
        this.typeC = typeC;
    }

    // Getters et Setters
    public Long getIdChambre() {
        return idChambre;
    }

    public void setIdChambre(Long idChambre) {
        this.idChambre = idChambre;
    }

    public Long getNumeroChambre() {
        return numeroChambre;
    }

    public void setNumeroChambre(Long numeroChambre) {
        this.numeroChambre = numeroChambre;
    }

    public TypeChambre getTypeC() {
        return typeC;
    }

    public void setTypeC(TypeChambre typeC) {
        this.typeC = typeC;
    }

    public Bloc getBloc() {
        return bloc;
    }

    public void setBloc(Bloc bloc) {
        this.bloc = bloc;
    }

    public Set<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(Set<Reservation> reservations) {
        this.reservations = reservations;
    }
}