package jauge;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class JaugeNaturelTest implements IJaugeTest {
    @Override
    public IJauge creerJauge(long vigieMin, long vigieMax, long depart) {
        return new JaugeNaturel(vigieMin, vigieMax, depart);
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

    /*
     * Partie 4 - 1.1 et 1.2
     * On a retire testLimiteVigieMaxInferieurVigieMin() et testMaxEgaleMin().
     * Au debut cette methode etait privee et sans try/catch : seule la
     * premiere exception sortait car elle arrete la methode.
     * Maintenant on capture l'exception dans deux try/catch separes.
     * Les variables sont declarees avant le try pour etre vues dans le catch.
     */
    @Test
    public void testCreationNonValide() {
        IJauge inverse = null;
        IJauge egale = null;

        try {
            inverse = creerJauge(78, 13, 0);
            fail("pas d'exception pour vigieMin > vigieMax");
        } catch (IllegalArgumentException e) {
            // l'affectation n'a pas eu lieu
            assertNull(inverse);
        }

        try {
            egale = creerJauge(-45, -45, -45);
            fail("pas d'exception pour vigieMin = vigieMax");
        } catch (IllegalArgumentException e) {
            assertNull(egale);
        }
    }

    /*
     * Partie 4 - 1.3
     * Avec new NullPointerException("Attention") ca compile sans throws
     * (RuntimeException = non controlee).
     * Avec ClassNotFoundException il faut ajouter throws ici, et aussi
     * dans la methode qui l'appelle (sinon erreur de compilation).
     */
    private void testExceptionControlee() throws ClassNotFoundException {
        throw new ClassNotFoundException("Attention");
    }

    // ce test finit en erreur (pas en echec) car l'exception n'est pas
    // capturee : JUnit la recoit. On le desactive pour garder la barre verte.
    @Disabled("partie 4 - 1.3 : en erreur expres")
    @Test
    public void testAppelExceptionControlee() throws ClassNotFoundException {
        testExceptionControlee();
    }
}
