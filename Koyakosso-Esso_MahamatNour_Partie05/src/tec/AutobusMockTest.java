package tec;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

/**
 * Bonus : tests de Autobus avec Mockito.
 *
 * @author Yassir MAHAMAT NOUR
 * @author Japhet KOYAKOSSO-ESSO
 */
class AutobusMockTest {

  // partie 4 : le bus verifie que le passager est dehors pour monter
  Passager creerPassagerDehors() {
    Passager p = mock(Passager.class);
    when(p.estDehors()).thenReturn(true);
    return p;
  }

  @Test
  void testDemanderPlaceAssise() {
    Autobus bus = new Autobus(1, 0);
    Passager p1 = creerPassagerDehors();
    Passager p2 = creerPassagerDehors();

    bus.demanderPlaceAssise(p1);
    bus.demanderPlaceAssise(p2);

    verify(p1).accepterPlaceAssise();
    verify(p2, never()).accepterPlaceAssise();
    assertFalse(bus.aPlaceAssise());
  }

  @Test
  void testDemanderPlaceDebout() {
    Autobus bus = new Autobus(0, 1);
    Passager p = creerPassagerDehors();

    bus.demanderPlaceDebout(p);

    verify(p).accepterPlaceDebout();
    assertFalse(bus.aPlaceDebout());
  }

  @Test
  void testDemanderChangerEnDebout() {
    Autobus bus = new Autobus(1, 1);
    Passager p = creerPassagerDehors();
    bus.demanderPlaceAssise(p);
    when(p.estAssis()).thenReturn(true);

    bus.demanderChangerEnDebout(p);

    verify(p).accepterPlaceDebout();
    assertTrue(bus.aPlaceAssise());
    assertFalse(bus.aPlaceDebout());
  }

  @Test
  void testDemanderSortie() {
    Autobus bus = new Autobus(1, 1);
    Passager p = creerPassagerDehors();
    bus.demanderPlaceDebout(p);
    when(p.estDebout()).thenReturn(true);

    bus.demanderSortie(p);

    verify(p).accepterSortie();
    assertTrue(bus.aPlaceDebout());
  }

  @Test
  void testAllerArretSuivant() throws UsagerInvalideException {
    Autobus bus = new Autobus(1, 1);
    Passager p1 = creerPassagerDehors();
    Passager p2 = creerPassagerDehors();
    bus.demanderPlaceAssise(p1);
    bus.demanderPlaceDebout(p2);

    bus.allerArretSuivant();
    bus.allerArretSuivant();

    verify(p1).nouvelArret(bus, 1);
    verify(p1).nouvelArret(bus, 2);
    verify(p2).nouvelArret(bus, 1);
    verify(p2).nouvelArret(bus, 2);
  }

  @Test
  void testPlusDArretApresSortie() throws UsagerInvalideException {
    Autobus bus = new Autobus(1, 1);
    Passager p = creerPassagerDehors();
    bus.demanderPlaceAssise(p);
    when(p.estAssis()).thenReturn(true);
    bus.demanderSortie(p);

    bus.allerArretSuivant();

    verify(p, never()).nouvelArret(any(Bus.class), anyInt());
  }
}
