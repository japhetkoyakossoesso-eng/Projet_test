package etatPassager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import etatPassager.EtatPassagerMonter.Etat;

class EtatPassagerMonterTest {

    private EtatPassagerMonter etatAssis;
    private EtatPassagerMonter etatDebout;

    @BeforeEach
    void initialiser() {
        etatAssis = new EtatPassagerMonter(Etat.ASSIS);
        etatDebout = new EtatPassagerMonter(Etat.DEBOUT);
    }

    @AfterEach
    void nettoyer() {
        etatAssis = null;
        etatDebout = null;
    }

    @Test
    void testEstExterieur() {
        assertFalse(etatAssis.estExterieur());
        assertFalse(etatDebout.estExterieur());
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
        assertEquals("<ASSIS>", etatAssis.toString());
        assertEquals("<DEBOUT>", etatDebout.toString());
    }
}
