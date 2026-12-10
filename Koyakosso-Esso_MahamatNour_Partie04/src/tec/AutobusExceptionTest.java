package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Partie 4 : tests des cas d'erreur de Autobus.
 *
 * @author Yassir MAHAMAT NOUR
 * @author Japhet KOYAKOSSO-ESSO
 */
class AutobusExceptionTest {

  // --- instanciation ---

  @Test
  void testCreationPlacesNegatives() {
    assertThrows(IllegalArgumentException.class, () -> new Autobus(-1, 2));
    assertThrows(IllegalArgumentException.class, () -> new Autobus(2, -1));
    assertThrows(IllegalArgumentException.class, () -> new Autobus(-3));
  }

  // --- monter ---

  @Test
  void testDemanderPlacePassagerNull() {
    Autobus bus = new Autobus(1, 1);
    assertThrows(IllegalArgumentException.class, () -> bus.demanderPlaceAssise(null));
    assertThrows(IllegalArgumentException.class, () -> bus.demanderPlaceDebout(null));
  }

  @Test
  void testDemanderPlacePassagerPasDehors() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    p.status = FauxPassager.ASSIS;

    assertThrows(IllegalStateException.class, () -> bus.demanderPlaceAssise(p));
    assertThrows(IllegalStateException.class, () -> bus.demanderPlaceDebout(p));
    assertEquals("???", p.message);
  }

  // passager stocke deux fois
  @Test
  void testMemePassagerDeuxFois() {
    Autobus bus = new Autobus(2, 2);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceAssise(p);
    // le faux reste "dehors", seul le tableau du bus peut voir le probleme

    assertThrows(IllegalStateException.class, () -> bus.demanderPlaceAssise(p));
    assertThrows(IllegalStateException.class, () -> bus.demanderPlaceDebout(p));
  }

  // --- changer de place ---

  @Test
  void testChangerPassagerPasDansLeBus() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    p.status = FauxPassager.ASSIS;

    assertThrows(IllegalStateException.class, () -> bus.demanderChangerEnDebout(p));
    p.status = FauxPassager.DEBOUT;
    assertThrows(IllegalStateException.class, () -> bus.demanderChangerEnAssis(p));
  }

  @Test
  void testChangerEnDeboutSansEtreAssis() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceDebout(p);
    p.status = FauxPassager.DEBOUT;

    assertThrows(IllegalStateException.class, () -> bus.demanderChangerEnDebout(p));
  }

  @Test
  void testChangerEnAssisSansEtreDebout() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceAssise(p);
    p.status = FauxPassager.ASSIS;

    assertThrows(IllegalStateException.class, () -> bus.demanderChangerEnAssis(p));
  }

  // --- sortie ---

  @Test
  void testSortiePassagerPasDansLeBus() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    p.status = FauxPassager.ASSIS;

    assertThrows(IllegalStateException.class, () -> bus.demanderSortie(p));
    assertEquals("???", p.message);
  }

  @Test
  void testSortiePassagerDehors() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceAssise(p);
    p.status = FauxPassager.DEHORS;

    assertThrows(IllegalStateException.class, () -> bus.demanderSortie(p));
  }

  // --- allerArretSuivant : exception controlee ---

  @Test
  void testAllerArretSuivantPassagerEnErreur() {
    Autobus bus = new Autobus(1, 1);
    FauxPassagerException p = new FauxPassagerException();
    bus.demanderPlaceAssise(p);

    UsagerInvalideException e =
        assertThrows(UsagerInvalideException.class, () -> bus.allerArretSuivant());
    assertSame(bus, e.quelTransport);
    assertSame(p, e.quelUsager);
  }

  // avec un vrai passager qui monte apres sa destination
  @Test
  void testPassagerMonteApresSaDestination() throws UsagerInvalideException {
    Autobus bus = new Autobus(1, 1);
    bus.allerArretSuivant();
    bus.allerArretSuivant(); // arret 2
    PassagerStandard p = new PassagerStandard("Jayne", 2);
    p.monterDans(bus);

    UsagerInvalideException e =
        assertThrows(UsagerInvalideException.class, () -> bus.allerArretSuivant());
    assertSame(p, e.quelUsager);
  }
}
