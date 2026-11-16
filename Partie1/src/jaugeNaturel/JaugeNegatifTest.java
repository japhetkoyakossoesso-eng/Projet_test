package jaugeNaturel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JaugeNegatifTest {
    @Test
    void testBorneLongMin() {
        JaugeNegatif jauge = new JaugeNegatif(Long.MIN_VALUE, 0, Long.MIN_VALUE);
        assertTrue(jauge.estBleu());
        assertEquals("<-9223372036854775808 [-9223372036854775808,0]>", jauge.toString());

        jauge.incrementer();
        assertTrue(jauge.estVert());
    }

    private JaugeNegatif jauge;

    @BeforeEach
    void initialiser() {
        jauge = new JaugeNegatif(-345, 67899, 100);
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
        jauge = new JaugeNegatif(10, 20, 12);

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
        JaugeNegatif sousLeMinimum = new JaugeNegatif(13, 15, 12);
        assertTrue(sousLeMinimum.estBleu());
        assertFalse(sousLeMinimum.estVert());
        assertFalse(sousLeMinimum.estRouge());

        JaugeNegatif auMinimum = new JaugeNegatif(13, 15, 13);
        assertTrue(auMinimum.estBleu());
        assertFalse(auMinimum.estVert());
        assertFalse(auMinimum.estRouge());
    }

    @Test
    void testSuperieurIntervalle() {
        JaugeNegatif auDessusDuMaximum = new JaugeNegatif(2, 8, 9);
        assertFalse(auDessusDuMaximum.estBleu());
        assertFalse(auDessusDuMaximum.estVert());
        assertTrue(auDessusDuMaximum.estRouge());

        JaugeNegatif auMaximum = new JaugeNegatif(2, 8, 8);
        assertFalse(auMaximum.estBleu());
        assertFalse(auMaximum.estVert());
        assertTrue(auMaximum.estRouge());
    }

    @Test
    void testLimiteVigieMaxInferieurVigieMin() {
        jauge = new JaugeNegatif(20, 10, 15);

        // Avec des seuils inversés, les conditions du bleu et du rouge se recouvrent.
        assertTrue(jauge.estBleu());
        assertFalse(jauge.estVert());
        assertTrue(jauge.estRouge());
    }

    @Test
    void testMaxEgaleMin() {
        JaugeNegatif auDessusDuSeuil = new JaugeNegatif(5, 5, 6);
        assertFalse(auDessusDuSeuil.estBleu());
        assertFalse(auDessusDuSeuil.estVert());
        assertTrue(auDessusDuSeuil.estRouge());

        JaugeNegatif auSeuil = new JaugeNegatif(5, 5, 5);
        assertTrue(auSeuil.estBleu());
        assertFalse(auSeuil.estVert());
        assertTrue(auSeuil.estRouge());
    }
}
