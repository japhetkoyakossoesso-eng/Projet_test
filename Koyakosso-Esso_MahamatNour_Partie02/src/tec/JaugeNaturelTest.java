package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests de la classe JaugeNaturel (repris de la partie 1).
 * Classe privée au paquetage tec, comme JaugeNaturel.
 *
 * @author Yassir MAHAMAT NOUR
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

    jauge.decrementer(); // 10 = min -> bleu
    assertTrue(jauge.estBleu());
    assertFalse(jauge.estVert());
    assertFalse(jauge.estRouge());

    jauge.incrementer(); // 11 -> vert
    assertFalse(jauge.estBleu());
    assertTrue(jauge.estVert());
    assertFalse(jauge.estRouge());

    jauge.incrementer();
    jauge.incrementer(); // 13 = max -> rouge
    assertFalse(jauge.estBleu());
    assertFalse(jauge.estVert());
    assertTrue(jauge.estRouge());
  }

  /** max &lt; min : parametres invalides, pas encore geres par la classe. */
  @Test
  void testLimiteVigieMaxInferieurVigieMin() {
    JaugeNaturel jauge = creerJauge(100, -100, 0);
    // bleue ET rouge en meme temps -> pas coherent
    assertTrue(jauge.estBleu());
    assertTrue(jauge.estRouge());
    assertFalse(jauge.estVert());
  }

  /** min = max. */
  @Test
  void testMaxEgaleMin() {
    JaugeNaturel jauge1 = creerJauge(50, 50, 10);
    assertTrue(jauge1.estBleu());
    assertFalse(jauge1.estVert());
    assertFalse(jauge1.estRouge());

    // min = max = depart -> bleu ET rouge
    JaugeNaturel jauge2 = creerJauge(50, 50, 50);
    assertTrue(jauge2.estBleu());
    assertFalse(jauge2.estVert());
    assertTrue(jauge2.estRouge());
  }
}
