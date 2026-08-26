package gestionaffectations.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "affecter")
public class Affecter {

    @EmbeddedId
    private AffecterId id = new AffecterId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codeEmp")
    @JoinColumn(name = "codeemp")
    private Employe employe;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codeLieu")
    @JoinColumn(name = "codelieu")
    private Lieu lieu;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_affectation", nullable = false)
    private Date date;

    public Affecter() {
    }

    public Affecter(Employe employe, Lieu lieu, Date date) {
        this.employe = employe;
        this.lieu = lieu;
        this.date = date;
        this.id = new AffecterId(employe.getCodeEmp(), lieu.getCodeLieu());
    }

    // Getters et Setters

    public AffecterId getId() {
        return id;
    }

    public void setId(AffecterId id) {
        this.id = id;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public Lieu getLieu() {
        return lieu;
    }

    public void setLieu(Lieu lieu) {
        this.lieu = lieu;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Affecter{" +
                "employe=" + (employe != null ? employe.getCodeEmp() : null) +
                ", lieu=" + (lieu != null ? lieu.getCodeLieu() : null) +
                ", date=" + date +
                '}';
    }
}
