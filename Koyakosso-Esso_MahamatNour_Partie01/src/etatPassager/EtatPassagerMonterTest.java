package etatPassager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EtatPassagerMonterTest implements IEtatPassagerTest {

    IEtatPassager etatPassagerAssis;
    IEtatPassager etatPassagerDebout;
    IEtatPassager etatPassagerDehors;

    // ces trois methodes sont les seules qui changent d'une classe de test a l'autre
    @Override
    public IEtatPassager creerAssis() {
        return new EtatPassagerMonter(EtatPassagerMonter.Etat.ASSIS);
    }

    // un EtatPassagerMonter est toujours deja monte : pas de passager dehors
    @Override
    public IEtatPassager creerDehors() {
        return null;
    }

    @Override
    public IEtatPassager creerDebout() {
        return new EtatPassagerMonter(EtatPassagerMonter.Etat.DEBOUT);
    }

    @Override
    @BeforeEach
    public void setUp() throws Exception {
        etatPassagerAssis = creerAssis();
        etatPassagerDebout = creerDebout();
        etatPassagerDehors = creerDehors();
    }

    @Override
    @AfterEach
    public void tearDown() throws Exception {
        etatPassagerAssis = null;
        etatPassagerDebout = null;
        etatPassagerDehors = null;
    }

    @Override
    @Test
    public void testEtatPassager() {
        assertNotNull(etatPassagerAssis);
        assertNotNull(etatPassagerDebout);
        assertNull(etatPassagerDehors);
    }

    @Override
    @Test
    public void testEstExterieur() {
        // personne n'est dehors
        assertFalse(etatPassagerAssis.estExterieur());
        assertFalse(etatPassagerDebout.estExterieur());
    }

    @Override
    @Test
    public void testEstAssis() {
        assertTrue(etatPassagerAssis.estAssis());
        assertFalse(etatPassagerAssis.estDebout());
        assertFalse(etatPassagerAssis.estExterieur());
    }

    @Override
    @Test
    public void testEstDebout() {
        assertTrue(etatPassagerDebout.estDebout());
        assertFalse(etatPassagerDebout.estAssis());
        assertFalse(etatPassagerDebout.estExterieur());
    }

    @Override
    @Test
    public void testEstInterieur() {
        // assis ou debout, on est toujours a l'interieur
        assertTrue(etatPassagerAssis.estInterieur());
        assertTrue(etatPassagerDebout.estInterieur());
    }
}
