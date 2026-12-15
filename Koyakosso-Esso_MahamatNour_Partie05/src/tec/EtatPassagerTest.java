package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests de la classe EtatPassager (repris de la partie 1).
 * Classe privée au paquetage tec, comme EtatPassager.
 */
class EtatPassagerTest {

  EtatPassager etatPassagerAssis;
  EtatPassager etatPassagerDebout;
  EtatPassager etatPassagerDehors;

  // on garde les methodes de fabrique de la partie 1
  EtatPassager creerAssis() {
    return new EtatPassager(EtatPassager.Etat.ASSIS);
  }

  EtatPassager creerDebout() {
    return new EtatPassager(EtatPassager.Etat.DEBOUT);
  }

  EtatPassager creerDehors() {
    return new EtatPassager(EtatPassager.Etat.DEHORS);
  }

  @BeforeEach
  void setUp() throws Exception {
    etatPassagerAssis = creerAssis();
    etatPassagerDebout = creerDebout();
    etatPassagerDehors = creerDehors();
  }

  @AfterEach
  void tearDown() throws Exception {
    etatPassagerAssis = null;
    etatPassagerDebout = null;
    etatPassagerDehors = null;
  }

  /** Les trois instances sont bien creees. */
  @Test
  void testEtatPassager() {
    assertNotNull(etatPassagerAssis);
    assertNotNull(etatPassagerDebout);
    assertNotNull(etatPassagerDehors);
  }

  /** Un passager dehors n'est ni assis ni debout. */
  @Test
  void testEstExterieur() {
    assertTrue(etatPassagerDehors.estExterieur());
    assertFalse(etatPassagerDehors.estAssis());
    assertFalse(etatPassagerDehors.estDebout());
  }

  /** Un passager assis n'est ni debout ni dehors. */
  @Test
  void testEstAssis() {
    assertTrue(etatPassagerAssis.estAssis());
    assertFalse(etatPassagerAssis.estDebout());
    assertFalse(etatPassagerAssis.estExterieur());
  }

  /** Un passager debout n'est ni assis ni dehors. */
  @Test
  void testEstDebout() {
    assertTrue(etatPassagerDebout.estDebout());
    assertFalse(etatPassagerDebout.estAssis());
    assertFalse(etatPassagerDebout.estExterieur());
  }

  /** Assis et debout sont a l'interieur, dehors non. */
  @Test
  void testEstInterieur() {
    assertTrue(etatPassagerAssis.estInterieur());
    assertTrue(etatPassagerDebout.estInterieur());
    assertFalse(etatPassagerDehors.estInterieur());
  }

  /** Partie 4 : un etat null est refuse. */
  @Test
  void testCreationNonValide() {
    assertThrows(IllegalArgumentException.class, () -> new EtatPassager(null));
  }
}
