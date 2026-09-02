package gestionaffectations;

import static org.junit.Assert.*;
import org.junit.Test;
import gestionaffectations.model.Lieu;

public class LieuTest {

    @Test
    public void testCreationEtGettersSetters() {
        Lieu lieu = new Lieu();

        lieu.setCodeLieu("LIEU01");
        lieu.setDesignation("ONG Mahafaly");
        lieu.setProvince("Toliara");

        assertNotNull("L'objet ne doit pas être nul", lieu);
        assertEquals("Le code lieu doit être LIEU01", "LIEU01", lieu.getCodeLieu());
        assertEquals("La désignation doit être ONG Mahafaly", "ONG Mahafaly", lieu.getDesignation());
        assertEquals("La province doit être Toliara", "Toliara", lieu.getProvince());
    }

    @Test
    public void testConstructeurAvecParametres() {
        Lieu lieu = new Lieu("LIEU02", "Centre sportif Ivato", "Antananarivo");

        assertEquals("LIEU02", lieu.getCodeLieu());
        assertEquals("Centre sportif Ivato", lieu.getDesignation());
        assertEquals("Antananarivo", lieu.getProvince());
    }
}