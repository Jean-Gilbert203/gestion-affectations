package gestionaffectations;

import static org.junit.Assert.*;
import org.junit.Test;
import gestionaffectations.model.Employe;

public class EmployeTest {

    @Test
    public void testCreationEtGettersSetters() {
        Employe emp = new Employe();

        emp.setCodeEmp("EMP001");
        emp.setNom("Gilbert");
        emp.setPoste("Developpeur");

        assertNotNull("L'objet ne doit pas être nul", emp);
        assertEquals("Le code employé doit être EMP001", "EMP001", emp.getCodeEmp());
        assertEquals("Le nom doit être Gilbert", "Gilbert", emp.getNom());
        assertEquals("Le poste doit être Developpeur", "Developpeur", emp.getPoste());
    }
}