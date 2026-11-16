package jaugeNaturel;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JaugeDistanceTest {
    @Test
    void testEcartsAuxBornesDeLong() {
        JaugeDistance jauge = new JaugeDistance(Long.MIN_VALUE, Long.MAX_VALUE, Long.MAX_VALUE);
        assertTrue(jauge.estRouge());
        assertFalse(jauge.estBleu());

        jauge.decrementer();
        assertTrue(jauge.estVert());
    }

    private JaugeDistance jauge;

    @BeforeEach
    void initialiser() {
        jauge = new JaugeDistance(-345, 67899, 100);
    }

    @AfterEach
    void nettoyer() {
        jauge = null;
    }

    @Test
    void testDansIntervalle() {
        assertFalse(jauge.estBleu());
        assertTrue(jauge.estVert());
        assertFalse(jauge.estRouge());
    }

    @Test
    void testDeplacer() {
        jauge = new JaugeDistance(10, 20, 12);

        jauge.decrementer();
        assertTrue(jauge.estVert());

        jauge.decrementer();
        assertTrue(jauge.estBleu());
        assertFalse(jauge.estVert());
        assertFalse(jauge.estRouge());

        jauge.incrementer();
        assertFalse(jauge.estBleu());
        assertTrue(jauge.estVert());
        assertFalse(jauge.estRouge());
    }

    @Test
    void testInferieurIntervalle() {
        JaugeDistance sousLeMinimum = new JaugeDistance(13, 15, 12);
        assertTrue(sousLeMinimum.estBleu());
        assertFalse(sousLeMinimum.estVert());
        assertFalse(sousLeMinimum.estRouge());

        JaugeDistance auMinimum = new JaugeDistance(13, 15, 13);
        assertTrue(auMinimum.estBleu());
        assertFalse(auMinimum.estVert());
        assertFalse(auMinimum.estRouge());
    }

    @Test
    void testSuperieurIntervalle() {
        JaugeDistance auDessusDuMaximum = new JaugeDistance(2, 8, 9);
        assertFalse(auDessusDuMaximum.estBleu());
        assertFalse(auDessusDuMaximum.estVert());
        assertTrue(auDessusDuMaximum.estRouge());

        JaugeDistance auMaximum = new JaugeDistance(2, 8, 8);
        assertFalse(auMaximum.estBleu());
        assertFalse(auMaximum.estVert());
        assertTrue(auMaximum.estRouge());
    }

    @Test
    void testLimiteVigieMaxInferieurVigieMin() {
        jauge = new JaugeDistance(20, 10, 15);

        // Avec des seuils inversés, les conditions du bleu et du rouge se recouvrent.
        assertTrue(jauge.estBleu());
        assertFalse(jauge.estVert());
        assertTrue(jauge.estRouge());
    }

    @Test
    void testMaxEgaleMin() {
        JaugeDistance auDessusDuSeuil = new JaugeDistance(5, 5, 6);
        assertFalse(auDessusDuSeuil.estBleu());
        assertFalse(auDessusDuSeuil.estVert());
        assertTrue(auDessusDuSeuil.estRouge());

        JaugeDistance auSeuil = new JaugeDistance(5, 5, 5);
        assertTrue(auSeuil.estBleu());
        assertFalse(auSeuil.estVert());
        assertTrue(auSeuil.estRouge());
    }
}
