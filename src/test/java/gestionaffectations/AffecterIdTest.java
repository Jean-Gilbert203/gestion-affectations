package gestionaffectations;

import static org.junit.Assert.*;
import org.junit.Test;
import gestionaffectations.model.AffecterId;

/**
 * Ce test se concentre sur equals()/hashCode() de la classe AffecterId, qui est une clé composite pour l'entité Affecter.
 */
public class AffecterIdTest {

    @Test
    public void testCreationEtGetters() {
        AffecterId id = new AffecterId("EMP001", "LIEU01");

        assertEquals("EMP001", id.getCodeEmp());
        assertEquals("LIEU01", id.getCodeLieu());
    }

    @Test
    public void testEqualsAvecMemesValeurs() {
        AffecterId id1 = new AffecterId("EMP001", "LIEU01");
        AffecterId id2 = new AffecterId("EMP001", "LIEU01");

        assertTrue("Deux AffecterId avec les mêmes valeurs doivent être égaux", id1.equals(id2));
        assertEquals("Le hashCode doit être identique pour deux objets égaux",
                id1.hashCode(), id2.hashCode());
    }

    @Test
    public void testEqualsAvecValeursDifferentes() {
        AffecterId id1 = new AffecterId("EMP001", "LIEU01");
        AffecterId id2 = new AffecterId("EMP002", "LIEU01");

        assertFalse("Deux AffecterId avec un codeEmp différent ne doivent pas être égaux",
                id1.equals(id2));
    }

    @Test
    public void testEqualsAvecNull() {
        AffecterId id1 = new AffecterId("EMP001", "LIEU01");

        assertFalse("Un AffecterId ne doit jamais être égal à null", id1.equals(null));
    }
}