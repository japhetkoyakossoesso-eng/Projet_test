package jaugeNaturel;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JaugeReelTest {
    @Test
    void testDeplacerAutourDeZero() {
        JaugeReel jauge = new JaugeReel(-1, 1, -1);
        assertTrue(jauge.estBleu());

        jauge.incrementer();
        assertTrue(jauge.estVert());
        jauge.incrementer();
        assertTrue(jauge.estRouge());

        jauge.decrementer();
        jauge.decrementer();
        assertTrue(jauge.estBleu());
    }

    private JaugeReel jauge;

    @BeforeEach
    void initialiser() {
        jauge = new JaugeReel(-345, 67899, 100);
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
        jauge = new JaugeReel(10, 20, 12);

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
        JaugeReel sousLeMinimum = new JaugeReel(13, 15, 12);
        assertTrue(sousLeMinimum.estBleu());
        assertFalse(sousLeMinimum.estVert());
        assertFalse(sousLeMinimum.estRouge());

        JaugeReel auMinimum = new JaugeReel(13, 15, 13);
        assertTrue(auMinimum.estBleu());
        assertFalse(auMinimum.estVert());
        assertFalse(auMinimum.estRouge());
    }

    @Test
    void testSuperieurIntervalle() {
        JaugeReel auDessusDuMaximum = new JaugeReel(2, 8, 9);
        assertFalse(auDessusDuMaximum.estBleu());
        assertFalse(auDessusDuMaximum.estVert());
        assertTrue(auDessusDuMaximum.estRouge());

        JaugeReel auMaximum = new JaugeReel(2, 8, 8);
        assertFalse(auMaximum.estBleu());
        assertFalse(auMaximum.estVert());
        assertTrue(auMaximum.estRouge());
    }

    @Test
    void testLimiteVigieMaxInferieurVigieMin() {
        jauge = new JaugeReel(20, 10, 15);

        // Avec des seuils inversés, les conditions du bleu et du rouge se recouvrent.
        assertTrue(jauge.estBleu());
        assertFalse(jauge.estVert());
        assertTrue(jauge.estRouge());
    }

    @Test
    void testMaxEgaleMin() {
        JaugeReel auDessusDuSeuil = new JaugeReel(5, 5, 6);
        assertFalse(auDessusDuSeuil.estBleu());
        assertFalse(auDessusDuSeuil.estVert());
        assertTrue(auDessusDuSeuil.estRouge());

        JaugeReel auSeuil = new JaugeReel(5, 5, 5);
        assertTrue(auSeuil.estBleu());
        assertFalse(auSeuil.estVert());
        assertTrue(auSeuil.estRouge());
    }
}
