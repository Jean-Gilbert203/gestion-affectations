package gestionaffectations;

import static org.junit.Assert.*;
import org.junit.Test;
import gestionaffectations.model.Affecter;
import gestionaffectations.model.Employe;
import gestionaffectations.model.Lieu;

import java.util.Date;

public class AffecterTest {

    @Test
    public void testConstructeurRelieBienLesTroisElements() {
        Employe emp = new Employe("EMP001", "Rakoto", "Jean", "Coach");
        Lieu lieu = new Lieu("LIEU01", "ONG Mahafaly", "Toliara");
        Date date = new Date();

        Affecter affecter = new Affecter(emp, lieu, date);

        assertNotNull("L'objet ne doit pas être nul", affecter);
        assertEquals("L'employé doit être celui passé au constructeur", emp, affecter.getEmploye());
        assertEquals("Le lieu doit être celui passé au constructeur", lieu, affecter.getLieu());
        assertEquals("La date doit être celle passée au constructeur", date, affecter.getDate());
    }

    @Test
    public void testIdEstAutomatiquementConstruit() {
        Employe emp = new Employe("EMP001", "Rakoto", "Jean", "Coach");
        Lieu lieu = new Lieu("LIEU01", "ONG Mahafaly", "Toliara");

        Affecter affecter = new Affecter(emp, lieu, new Date());

        assertNotNull("L'id composite doit être généré automatiquement", affecter.getId());
        assertEquals("EMP001", affecter.getId().getCodeEmp());
        assertEquals("LIEU01", affecter.getId().getCodeLieu());
    }

    @Test
    public void testModificationDeDate() {
        Employe emp = new Employe("EMP001", "Rakoto", "Jean", "Coach");
        Lieu lieu = new Lieu("LIEU01", "ONG Mahafaly", "Toliara");
        Date dateInitiale = new Date(0); 
        Date nouvelleDate = new Date();

        Affecter affecter = new Affecter(emp, lieu, dateInitiale);
        affecter.setDate(nouvelleDate);

        assertEquals("La date doit avoir été mise à jour", nouvelleDate, affecter.getDate());
    }
}
