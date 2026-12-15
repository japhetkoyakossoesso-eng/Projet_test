package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests de Autobus avec FauxPassager.
 *
 * @author Yassir MAHAMAT NOUR
 * @author Japhet KOYAKOSSO-ESSO
 */
class AutobusTest {

  @Test
  void testInstanciationPlacesAssisesEtDebout() {
    Autobus bus = new Autobus(2, 3);
    assertTrue(bus.aPlaceAssise());
    assertTrue(bus.aPlaceDebout());
  }

  @Test
  void testInstanciationSeulementAssis() {
    Autobus bus = new Autobus(2, 0);
    assertTrue(bus.aPlaceAssise());
    assertFalse(bus.aPlaceDebout());
  }

  @Test
  void testInstanciationSeulementDebout() {
    Autobus bus = new Autobus(0, 3);
    assertFalse(bus.aPlaceAssise());
    assertTrue(bus.aPlaceDebout());
  }

  @Test
  void testInstanciationAucunePlace() {
    Autobus bus = new Autobus(0, 0);
    assertFalse(bus.aPlaceAssise());
    assertFalse(bus.aPlaceDebout());
  }

  // partie 4 : deuxieme constructeur, autant d'assis que de debout
  @Test
  void testInstanciationUnParametre() {
    Autobus bus = new Autobus(1);
    assertTrue(bus.aPlaceAssise());
    assertTrue(bus.aPlaceDebout());

    bus.demanderPlaceAssise(new FauxPassager());
    bus.demanderPlaceDebout(new FauxPassager());
    assertFalse(bus.aPlaceAssise());
    assertFalse(bus.aPlaceDebout());
  }

  @Test
  void testDemanderPlaceAssise() {
    Autobus bus = new Autobus(1, 0);
    FauxPassager p1 = new FauxPassager();

    bus.demanderPlaceAssise(p1);

    assertEquals(":accepterPlaceAssise:", p1.message);
    assertFalse(bus.aPlaceAssise());
  }

  @Test
  void testDemanderPlaceAssiseRefusee() {
    Autobus bus = new Autobus(1, 0);
    bus.demanderPlaceAssise(new FauxPassager());

    FauxPassager p2 = new FauxPassager();
    bus.demanderPlaceAssise(p2);

    // plus de place
    assertEquals("???", p2.message);
  }

  @Test
  void testDemanderPlaceDebout() {
    Autobus bus = new Autobus(0, 1);
    FauxPassager p1 = new FauxPassager();

    bus.demanderPlaceDebout(p1);

    assertEquals(":accepterPlaceDebout:", p1.message);
    assertFalse(bus.aPlaceDebout());
  }

  @Test
  void testDemanderPlaceDeboutRefusee() {
    Autobus bus = new Autobus(0, 1);
    bus.demanderPlaceDebout(new FauxPassager());

    FauxPassager p2 = new FauxPassager();
    bus.demanderPlaceDebout(p2);

    assertEquals("???", p2.message);
  }

  @Test
  void testDemanderChangerEnDebout() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceAssise(p);
    p.status = FauxPassager.ASSIS;

    bus.demanderChangerEnDebout(p);

    assertEquals(":accepterPlaceDebout:", p.message);
    assertTrue(bus.aPlaceAssise());
    assertFalse(bus.aPlaceDebout());
  }

  @Test
  void testDemanderChangerEnAssis() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceDebout(p);
    p.status = FauxPassager.DEBOUT;

    bus.demanderChangerEnAssis(p);

    assertEquals(":accepterPlaceAssise:", p.message);
    assertFalse(bus.aPlaceAssise());
    assertTrue(bus.aPlaceDebout());
  }

  @Test
  void testChangerDePlaceRefuse() {
    Autobus bus = new Autobus(1, 0);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceAssise(p);
    p.status = FauxPassager.ASSIS;
    p.message = "???";

    bus.demanderChangerEnDebout(p);

    assertEquals("???", p.message);
    assertFalse(bus.aPlaceAssise());
  }

  @Test
  void testDemanderSortieAssis() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceAssise(p);
    p.status = FauxPassager.ASSIS;

    bus.demanderSortie(p);

    assertEquals(":accepterSortie:", p.message);
    assertTrue(bus.aPlaceAssise());
  }

  @Test
  void testDemanderSortieDebout() {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceDebout(p);
    p.status = FauxPassager.DEBOUT;

    bus.demanderSortie(p);

    assertEquals(":accepterSortie:", p.message);
    assertTrue(bus.aPlaceDebout());
  }

  @Test
  void testAllerArretSuivant() throws UsagerInvalideException {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p1 = new FauxPassager();
    FauxPassager p2 = new FauxPassager();
    bus.demanderPlaceAssise(p1);
    bus.demanderPlaceDebout(p2);

    bus.allerArretSuivant();
    assertEquals(":nouvelArret 1:", p1.message);
    assertEquals(":nouvelArret 1:", p2.message);

    bus.allerArretSuivant();
    assertEquals(":nouvelArret 2:", p1.message);
    assertEquals(":nouvelArret 2:", p2.message);
  }

  @Test
  void testAllerArretSuivantApresSortie() throws UsagerInvalideException {
    Autobus bus = new Autobus(1, 1);
    FauxPassager p = new FauxPassager();
    bus.demanderPlaceAssise(p);
    p.status = FauxPassager.ASSIS;
    bus.demanderSortie(p);

    bus.allerArretSuivant();

    // il est sorti donc pas de nouvelArret
    assertEquals(":accepterSortie:", p.message);
  }

  @Test
  void testBusVideAllerArretSuivant() throws UsagerInvalideException {
    Autobus bus = new Autobus(2, 2);
    bus.allerArretSuivant();
    assertEquals("[arret:1, assis:0, debout:0]", bus.toString());
  }

  @Test
  void testToString() {
    Autobus bus = new Autobus(2, 2);
    FauxPassager p1 = new FauxPassager();
    FauxPassager p2 = new FauxPassager();
    bus.demanderPlaceAssise(p1);
    p1.status = FauxPassager.ASSIS;
    bus.demanderPlaceDebout(p2);
    p2.status = FauxPassager.DEBOUT;

    assertEquals("[arret:0, assis:1, debout:1]", bus.toString());
  }
}
