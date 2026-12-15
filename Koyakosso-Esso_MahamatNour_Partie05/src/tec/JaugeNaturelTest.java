package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests de la classe JaugeNaturel (repris de la partie 1).
 * Classe privée au paquetage tec, comme JaugeNaturel.
 */
class JaugeNaturelTest {

  // methode de fabrique gardee de la partie 1
  JaugeNaturel creerJauge(long vigieMin, long vigieMax, long depart) {
    return new JaugeNaturel(vigieMin, vigieMax, depart);
  }

  // une jauge pour chaque situation a tester
  JaugeNaturel jaugeVerte;      // depart dans l'intervalle
  JaugeNaturel jaugeEnDessous;  // depart < min
  JaugeNaturel jaugeSurMin;     // depart = min
  JaugeNaturel jaugeAuDessus;   // depart > max
  JaugeNaturel jaugeSurMax;     // depart = max

  @BeforeEach
  void setUp() throws Exception {
    jaugeVerte = creerJauge(-345, 67899, 100);
    jaugeEnDessous = creerJauge(345, 67899, 100);
    jaugeSurMin = creerJauge(345, 67899, 345);
    jaugeAuDessus = creerJauge(-50, 50, 200);
    jaugeSurMax = creerJauge(-50, 50, 50);
  }

  @AfterEach
  void tearDown() throws Exception {
    jaugeVerte = null;
    jaugeEnDessous = null;
    jaugeSurMin = null;
    jaugeAuDessus = null;
    jaugeSurMax = null;
  }

  /** Depart dans l'intervalle : la jauge est verte. */
  @Test
  void testDansIntervalle() {
    assertFalse(jaugeVerte.estBleu());
    assertTrue(jaugeVerte.estVert());
    assertFalse(jaugeVerte.estRouge());
  }

  /** Depart inferieur ou egal a min : la jauge est bleue. */
  @Test
  void testInferieurIntervalle() {
    assertTrue(jaugeEnDessous.estBleu());
    assertFalse(jaugeEnDessous.estVert());
    assertFalse(jaugeEnDessous.estRouge());

    assertTrue(jaugeSurMin.estBleu());
    assertFalse(jaugeSurMin.estVert());
    assertFalse(jaugeSurMin.estRouge());
  }

  /** Depart superieur ou egal a max : la jauge est rouge. */
  @Test
  void testSuperieurIntervalle() {
    assertFalse(jaugeAuDessus.estBleu());
    assertFalse(jaugeAuDessus.estVert());
    assertTrue(jaugeAuDessus.estRouge());

    assertFalse(jaugeSurMax.estBleu());
    assertFalse(jaugeSurMax.estVert());
    assertTrue(jaugeSurMax.estRouge());
  }

  /** On deplace le niveau et on regarde la couleur changer. */
  @Test
  void testDeplacement() {
    JaugeNaturel jauge = creerJauge(10, 13, 11);

    jauge.decrementer(); // 10 = min donc bleu
    assertTrue(jauge.estBleu());
    assertFalse(jauge.estVert());
    assertFalse(jauge.estRouge());

    jauge.incrementer(); // 11 donc vert
    assertFalse(jauge.estBleu());
    assertTrue(jauge.estVert());
    assertFalse(jauge.estRouge());

    jauge.incrementer();
    jauge.incrementer(); // 13 = max donc rouge
    assertFalse(jauge.estBleu());
    assertFalse(jauge.estVert());
    assertTrue(jauge.estRouge());
  }

  /**
   * Partie 4 : min &gt; max ou min = max, la creation doit echouer.
   * (remplace testLimiteVigieMaxInferieurVigieMin et testMaxEgaleMin)
   */
  @Test
  void testCreationNonValide() {
    assertThrows(IllegalArgumentException.class, () -> creerJauge(78, 13, 0));
    assertThrows(IllegalArgumentException.class, () -> creerJauge(-45, -45, -45));
  }
}
