package jaugeNaturel;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class jaugeNaturelTest {

    // on prepare une jauge pour chaque situation a tester
    jaugeNaturel jaugeVerte;      // depart dans l'intervalle
    jaugeNaturel jaugeEnDessous;  // depart < min
    jaugeNaturel jaugeSurMin;     // depart = min
    jaugeNaturel jaugeAuDessus;   // depart > max
    jaugeNaturel jaugeSurMax;     // depart = max

    @BeforeEach
    void initialiser() throws Exception {
        jaugeVerte = new jaugeNaturel(-345, 67899, 100);
        jaugeEnDessous = new jaugeNaturel(345, 67899, 100);
        jaugeSurMin = new jaugeNaturel(345, 67899, 345);
        jaugeAuDessus = new jaugeNaturel(-50, 50, 200);
        jaugeSurMax = new jaugeNaturel(-50, 50, 50);
    }

    @AfterEach
    void nettoyer() throws Exception {
        jaugeVerte = null;
        jaugeEnDessous = null;
        jaugeSurMin = null;
        jaugeAuDessus = null;
        jaugeSurMax = null;
    }

    @Test
    void testDansIntervalle() {
        assertFalse(jaugeVerte.estBleu());
        assertTrue(jaugeVerte.estVert());
        assertFalse(jaugeVerte.estRouge());
    }

    @Test
    void testInferieurIntervalle() {
        // cas 1 : depart < min
        assertTrue(jaugeEnDessous.estBleu());
        assertFalse(jaugeEnDessous.estVert());
        assertFalse(jaugeEnDessous.estRouge());

        // cas 2 : depart = min
        assertTrue(jaugeSurMin.estBleu());
        assertFalse(jaugeSurMin.estVert());
        assertFalse(jaugeSurMin.estRouge());
    }

    @Test
    void testSuperieurIntervalle() {
        // cas 1 : depart > max
        assertFalse(jaugeAuDessus.estBleu());
        assertFalse(jaugeAuDessus.estVert());
        assertTrue(jaugeAuDessus.estRouge());

        // cas 2 : depart = max
        assertFalse(jaugeSurMax.estBleu());
        assertFalse(jaugeSurMax.estVert());
        assertTrue(jaugeSurMax.estRouge());
    }

    @Test
    void testDeplacer() {
        jaugeNaturel jauge = new jaugeNaturel(10, 13, 11);

        // on descend a 10 = min, la jauge devient bleue
        jauge.decrementer();
        assertTrue(jauge.estBleu());
        assertFalse(jauge.estVert());
        assertFalse(jauge.estRouge());

        // on remonte a 11, on revient dans l'intervalle
        jauge.incrementer();
        assertFalse(jauge.estBleu());
        assertTrue(jauge.estVert());
        assertFalse(jauge.estRouge());

        // on monte jusqu'a 13 = max, la jauge devient rouge
        jauge.incrementer();
        jauge.incrementer();
        assertFalse(jauge.estBleu());
        assertFalse(jauge.estVert());
        assertTrue(jauge.estRouge());
    }

    @Test
    void testLimiteVigieMaxInferieurVigieMin() {
        // max < min : parametre invalide, pas encore gere par la classe
        jaugeNaturel jauge = new jaugeNaturel(100, -100, 0);

        // la jauge est bleue ET rouge en meme temps -> etat pas coherent
        assertTrue(jauge.estBleu());
        assertTrue(jauge.estRouge());
        assertFalse(jauge.estVert());
    }

    @Test
    void testMaxEgaleMin() {
        // cas 1 : min = max, depart en dessous -> seulement bleu, c'est coherent
        jaugeNaturel jauge1 = new jaugeNaturel(50, 50, 10);
        assertTrue(jauge1.estBleu());
        assertFalse(jauge1.estVert());
        assertFalse(jauge1.estRouge());

        // cas 2 : min = max = depart -> bleu ET rouge, pas coherent
        jaugeNaturel jauge2 = new jaugeNaturel(50, 50, 50);
        assertTrue(jauge2.estBleu());
        assertFalse(jauge2.estVert());
        assertTrue(jauge2.estRouge());
    }
}
