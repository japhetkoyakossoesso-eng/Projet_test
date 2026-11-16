package jauge;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JaugeDistanceTest implements IJaugeTest {
    @Override
    public IJauge creerJauge(long vigieMin, long vigieMax, long depart) {
        return new JaugeDistance(vigieMin, vigieMax, depart);
    }

    IJauge jaugeVerte;
    IJauge jaugeEnDessous;
    IJauge jaugeSurMin;
    IJauge jaugeAuDessus;
    IJauge jaugeSurMax;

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
        assertTrue(jaugeEnDessous.estBleu());
        assertFalse(jaugeEnDessous.estVert());
        assertFalse(jaugeEnDessous.estRouge());

        assertTrue(jaugeSurMin.estBleu());
        assertFalse(jaugeSurMin.estVert());
        assertFalse(jaugeSurMin.estRouge());
    }

    @Override
    @Test
    public void testSuperieurIntervalle() {
        assertFalse(jaugeAuDessus.estBleu());
        assertFalse(jaugeAuDessus.estVert());
        assertTrue(jaugeAuDessus.estRouge());

        assertFalse(jaugeSurMax.estBleu());
        assertFalse(jaugeSurMax.estVert());
        assertTrue(jaugeSurMax.estRouge());
    }

    @Override
    @Test
    public void testDeplacement() {
        IJauge jauge = creerJauge(10, 13, 11);

        jauge.decrementer();
        assertTrue(jauge.estBleu());
        assertFalse(jauge.estVert());
        assertFalse(jauge.estRouge());

        jauge.incrementer();
        assertFalse(jauge.estBleu());
        assertTrue(jauge.estVert());
        assertFalse(jauge.estRouge());

        jauge.incrementer();
        jauge.incrementer();
        assertFalse(jauge.estBleu());
        assertFalse(jauge.estVert());
        assertTrue(jauge.estRouge());
    }

    @Override
    @Test
    public void testLimiteVigieMaxInferieurVigieMin() {
        IJauge jauge = creerJauge(100, -100, 0);

        assertTrue(jauge.estBleu());
        assertTrue(jauge.estRouge());
        assertFalse(jauge.estVert());
    }

    @Override
    @Test
    public void testMaxEgaleMin() {
        IJauge jauge1 = creerJauge(50, 50, 10);
        assertTrue(jauge1.estBleu());
        assertFalse(jauge1.estVert());
        assertFalse(jauge1.estRouge());

        IJauge jauge2 = creerJauge(50, 50, 50);
        assertTrue(jauge2.estBleu());
        assertFalse(jauge2.estVert());
        assertTrue(jauge2.estRouge());
    }
}
