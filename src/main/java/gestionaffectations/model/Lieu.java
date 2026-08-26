package gestionaffectations.model;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "lieu")
public class Lieu {

    @Id
    @Column(name = "codelieu", length = 20)
    private String codeLieu;

    @Column(name = "designation", nullable = false, length = 100)
    private String designation;

    @Column(name = "province", length = 50)
    private String province;

    // Un lieu peut accueillir plusieurs affectations (relation inverse)
    @OneToMany(mappedBy = "lieu", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Affecter> affectations = new HashSet<>();

    public Lieu() {
    }

    public Lieu(String codeLieu, String designation, String province) {
        this.codeLieu = codeLieu;
        this.designation = designation;
        this.province = province;
    }

    // Getters et Setters

    public String getCodeLieu() {
        return codeLieu;
    }

    public void setCodeLieu(String codeLieu) {
        this.codeLieu = codeLieu;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public Set<Affecter> getAffectations() {
        return affectations;
    }

    public void setAffectations(Set<Affecter> affectations) {
        this.affectations = affectations;
    }

    @Override
    public String toString() {
        return "Lieu{" +
                "codeLieu='" + codeLieu + '\'' +
                ", designation='" + designation + '\'' +
                ", province='" + province + '\'' +
                '}';
    }
}
