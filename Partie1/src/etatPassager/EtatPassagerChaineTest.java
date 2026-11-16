package etatPassager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import etatPassager.EtatPassagerChaine.Etat;

class EtatPassagerChaineTest {

    private EtatPassagerChaine etatDehors;
    private EtatPassagerChaine etatAssis;
    private EtatPassagerChaine etatDebout;

    @BeforeEach
    void initialiser() {
        etatDehors = new EtatPassagerChaine(Etat.dehors);
        etatAssis = new EtatPassagerChaine(Etat.assis);
        etatDebout = new EtatPassagerChaine(Etat.debout);
    }

    @AfterEach
    void nettoyer() {
        etatDehors = null;
        etatAssis = null;
        etatDebout = null;
    }

    @Test
    void testEstExterieur() {
        assertFalse(etatDehors.estAssis());
        assertFalse(etatDehors.estDebout());
        assertTrue(etatDehors.estExterieur());
    }

    @Test
    void testEstAssis() {
        assertTrue(etatAssis.estAssis());
        assertFalse(etatAssis.estDebout());
        assertFalse(etatAssis.estExterieur());
    }

    @Test
    void testEstDebout() {
        assertFalse(etatDebout.estAssis());
        assertTrue(etatDebout.estDebout());
        assertFalse(etatDebout.estExterieur());
    }

    @Test
    void testEstInterieur() {
    	// cas 1 : avec debout
        assertTrue(etatDebout.estInterieur());
        assertFalse(etatDebout.estExterieur());
        //cas 2 : avec assis
        assertTrue(etatAssis.estInterieur());
        assertFalse(etatAssis.estExterieur());
    }

    @Test
    void testToString() {
        assertEquals("<assis>", etatAssis.toString());
        assertEquals("<debout>", etatDebout.toString());
        assertEquals("<dehors>", etatDehors.toString());
    }
}
