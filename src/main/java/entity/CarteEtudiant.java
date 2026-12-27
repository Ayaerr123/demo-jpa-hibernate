package entity;

import javax.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "carte_etudiant")
public class CarteEtudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 50, unique = true)
    private String numero;
    @Column(name = "date_expiration")
    private LocalDate dateExpiration;

    @OneToOne(optional = false)
    @JoinColumn(name = "etudiant_id",nullable = false, unique = true)
    private Etudiant etudiant;

    public CarteEtudiant() {
    }

    public CarteEtudiant(String numero, LocalDate dateExpiration, Etudiant etudiant) {
        this.numero = numero;
        this.dateExpiration = dateExpiration;
        this.etudiant = etudiant;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    @Override
    public String toString() {
        return id + " " + numero + " " + dateExpiration;
    }
}
