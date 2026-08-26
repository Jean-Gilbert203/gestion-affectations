package gestionaffectations.model;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "employe")
public class Employe {

    @Id
    @Column(name = "codeemp", length = 20)
    private String codeEmp;

    @Column(name = "nom", nullable = false, length = 50)
    private String nom;

    @Column(name = "prenom", length = 50)
    private String prenom;

    @Column(name = "poste", length = 50)
    private String poste;

    // Un employé peut avoir plusieurs affectations (relation inverse)
    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Affecter> affectations = new HashSet<>();

    public Employe() {
    }

    public Employe(String codeEmp, String nom, String prenom, String poste) {
        this.codeEmp = codeEmp;
        this.nom = nom;
        this.prenom = prenom;
        this.poste = poste;
    }

    // Getters et Setters

    public String getCodeEmp() {
        return codeEmp;
    }

    public void setCodeEmp(String codeEmp) {
        this.codeEmp = codeEmp;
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

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public Set<Affecter> getAffectations() {
        return affectations;
    }

    public void setAffectations(Set<Affecter> affectations) {
        this.affectations = affectations;
    }

    @Override
    public String toString() {
        return "Employe{" +
                "codeEmp='" + codeEmp + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", poste='" + poste + '\'' +
                '}';
    }
}
