package jauge;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JaugeDistanceTest implements IJaugeTest {

    // c'est la seule methode qui change d'une classe de test a l'autre
    @Override
    public IJauge creerJauge(long vigieMin, long vigieMax, long depart) {
        return new JaugeDistance(vigieMin, vigieMax, depart);
    }

    // on prepare une jauge pour chaque situation a tester
    IJauge jaugeVerte;      // depart dans l'intervalle
    IJauge jaugeEnDessous;  // depart < min
    IJauge jaugeSurMin;     // depart = min
    IJauge jaugeAuDessus;   // depart > max
    IJauge jaugeSurMax;     // depart = max

    @Override
    @BeforeEach
    public void setUp() throws Exception {
        jaugeVerte = creerJauge(-345, 67899, 100);
        jaugeEnDessous = creerJauge(345, 67899, 100);
        jaugeSurMin = creerJauge(345, 67899, 345);
        jaugeAuDessus = creerJauge(-50, 50, 200);
        jaugeSurMax = creerJauge(-50, 50, 50);
    }

    @Override
    @AfterEach
    public void tearDown() throws Exception {
        jaugeVerte = null;
        jaugeEnDessous = null;
        jaugeSurMin = null;
        jaugeAuDessus = null;
        jaugeSurMax = null;
    }

    @Override
    @Test
    public void testDansIntervalle() {
        assertFalse(jaugeVerte.estBleu());
        assertTrue(jaugeVerte.estVert());
        assertFalse(jaugeVerte.estRouge());
    }

    @Override
    @Test
    public void testInferieurIntervalle() {
        // cas 1 : depart < min
        assertTrue(jaugeEnDessous.estBleu());
        assertFalse(jaugeEnDessous.estVert());
        assertFalse(jaugeEnDessous.estRouge());

        // cas 2 : depart = min
        assertTrue(jaugeSurMin.estBleu());
        assertFalse(jaugeSurMin.estVert());
        assertFalse(jaugeSurMin.estRouge());
    }

    @Override
    @Test
    public void testSuperieurIntervalle() {
        // cas 1 : depart > max
        assertFalse(jaugeAuDessus.estBleu());
        assertFalse(jaugeAuDessus.estVert());
        assertTrue(jaugeAuDessus.estRouge());

        // cas 2 : depart = max
        assertFalse(jaugeSurMax.estBleu());
        assertFalse(jaugeSurMax.estVert());
        assertTrue(jaugeSurMax.estRouge());
    }

    @Override
    @Test
    public void testDeplacement() {
        IJauge jauge = creerJauge(10, 13, 11);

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

    @Override
    @Test
    public void testLimiteVigieMaxInferieurVigieMin() {
        // max < min : parametre invalide, pas encore gere par la classe
        IJauge jauge = creerJauge(100, -100, 0);

        // la jauge est bleue ET rouge en meme temps -> etat pas coherent
        assertTrue(jauge.estBleu());
        assertTrue(jauge.estRouge());
        assertFalse(jauge.estVert());
    }

    @Override
    @Test
    public void testMaxEgaleMin() {
        // cas 1 : min = max, depart en dessous -> seulement bleu, c'est coherent
        IJauge jauge1 = creerJauge(50, 50, 10);
        assertTrue(jauge1.estBleu());
        assertFalse(jauge1.estVert());
        assertFalse(jauge1.estRouge());

        // cas 2 : min = max = depart -> bleu ET rouge, pas coherent
        IJauge jauge2 = creerJauge(50, 50, 50);
        assertTrue(jauge2.estBleu());
        assertFalse(jauge2.estVert());
        assertTrue(jauge2.estRouge());
    }
}
