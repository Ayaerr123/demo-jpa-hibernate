package entity;

import javax.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "etudiant")
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 100)
    private String nom;
    @Column(length = 100)
    private String prenom;
    private Integer age;
    @Column(length = 150)
    private String email;

    @ManyToOne(optional = false)
    @JoinColumn(name = "departement_id", nullable = false)
    private Departement departement;

    @OneToOne(mappedBy = "etudiant")
    private CarteEtudiant carte;

    @ManyToMany
    @JoinTable(name = "etudiant_cours",
            joinColumns = @JoinColumn(name = "etudiant_id"),
            inverseJoinColumns = @JoinColumn(name = "cours_id"))
    private Set<Cours> cours = new HashSet<>();

    public Etudiant() {
    }

    public Etudiant(String nom, String prenom, Integer age, String email, Departement departement) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.email = email;
        this.departement = departement;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    public CarteEtudiant getCarte() {
        return carte;
    }

    public void setCarte(CarteEtudiant carte) {
        this.carte = carte;
    }

    public Set<Cours> getCours() {
        return cours;
    }

    public void setCours(Set<Cours> cours) {
        this.cours = cours;
    }

    @Override
    public String toString() {
        return id + " " + nom + " " + prenom + " " + age + " " + email;
    }
}
