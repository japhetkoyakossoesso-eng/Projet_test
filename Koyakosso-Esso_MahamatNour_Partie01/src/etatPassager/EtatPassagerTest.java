package etatPassager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EtatPassagerTest implements IEtatPassagerTest {

    IEtatPassager etatPassagerAssis;
    IEtatPassager etatPassagerDebout;
    IEtatPassager etatPassagerDehors;

    // ces trois methodes sont les seules qui changent d'une classe de test a l'autre
    @Override
    public IEtatPassager creerAssis() {
        return new EtatPassager(EtatPassager.Etat.ASSIS);
    }

    @Override
    public IEtatPassager creerDehors() {
        return new EtatPassager(EtatPassager.Etat.DEHORS);
    }

    @Override
    public IEtatPassager creerDebout() {
        return new EtatPassager(EtatPassager.Etat.DEBOUT);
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
        assertNotNull(etatPassagerDehors);
    }

    @Override
    @Test
    public void testEstExterieur() {
        assertTrue(etatPassagerDehors.estExterieur());
        assertFalse(etatPassagerDehors.estAssis());
        assertFalse(etatPassagerDehors.estDebout());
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
        // assis et debout sont a l'interieur, dehors non
        assertTrue(etatPassagerAssis.estInterieur());
        assertTrue(etatPassagerDebout.estInterieur());
        assertFalse(etatPassagerDehors.estInterieur());
    }
}
