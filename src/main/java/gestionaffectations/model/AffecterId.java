package gestionaffectations.model;

import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/**
 * Clé composite de la table AFFECTER, formée de codeEmp et codeLieu
 * (ce sont les deux colonnes soulignées dans le modèle : clé primaire composée).
 */
@Embeddable
public class AffecterId implements Serializable {

    private String codeEmp;
    private String codeLieu;

    public AffecterId() {
    }

    public AffecterId(String codeEmp, String codeLieu) {
        this.codeEmp = codeEmp;
        this.codeLieu = codeLieu;
    }

    public String getCodeEmp() {
        return codeEmp;
    }

    public void setCodeEmp(String codeEmp) {
        this.codeEmp = codeEmp;
    }

    public String getCodeLieu() {
        return codeLieu;
    }

    public void setCodeLieu(String codeLieu) {
        this.codeLieu = codeLieu;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AffecterId that = (AffecterId) o;
        return Objects.equals(codeEmp, that.codeEmp) &&
                Objects.equals(codeLieu, that.codeLieu);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codeEmp, codeLieu);
    }
}
