package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Partie 4 : tests des cas d'erreur de PassagerStandard.
 * On les met a part pour garder PassagerStandardTest lisible.
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
class PassagerStandardExceptionTest {

  PassagerStandard creerPassager() {
    return new PassagerStandard("Kaylee", 5);
  }

  // --- instanciation ---

  @Test
  void testCreationNomNull() {
    assertThrows(IllegalArgumentException.class, () -> new PassagerStandard(null, 5));
  }

  @Test
  void testCreationNomVide() {
    assertThrows(IllegalArgumentException.class, () -> new PassagerStandard("", 5));
  }

  @Test
  void testCreationDestinationInvalide() {
    assertThrows(IllegalArgumentException.class, () -> new PassagerStandard("Kaylee", 0));
    assertThrows(IllegalArgumentException.class, () -> new PassagerStandard("Kaylee", -3));
    assertThrows(IllegalArgumentException.class, () -> new PassagerStandard(-1));
  }

  // --- etat incoherent ---

  @Test
  void testAccepterSortieDejaDehors() {
    PassagerStandard p = creerPassager();
    assertThrows(IllegalStateException.class, () -> p.accepterSortie());
  }

  @Test
  void testAccepterPlaceAssiseDejaAssis() {
    PassagerStandard p = creerPassager();
    p.accepterPlaceAssise();
    assertThrows(IllegalStateException.class, () -> p.accepterPlaceAssise());
  }

  @Test
  void testAccepterPlaceDeboutDejaDebout() {
    PassagerStandard p = creerPassager();
    p.accepterPlaceDebout();
    assertThrows(IllegalStateException.class, () -> p.accepterPlaceDebout());
  }

  // --- nouvelArret ---

  @Test
  void testNouvelArretBusNull() {
    PassagerStandard p = creerPassager();
    p.accepterPlaceAssise();
    assertThrows(IllegalArgumentException.class, () -> p.nouvelArret(null, 1));
  }

  @Test
  void testNouvelArretDehors() {
    PassagerStandard p = creerPassager();
    FauxBusVide bus = new FauxBusVide();

    assertThrows(IllegalStateException.class, () -> p.nouvelArret(bus, 1));
    assertEquals("???", bus.message);
  }

  // destination < numero d'arret
  @Test
  void testNouvelArretApresDestination() {
    PassagerStandard p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceDebout();

    assertThrows(IllegalStateException.class, () -> p.nouvelArret(bus, 6));
    assertEquals("???", bus.message);
  }

  // --- monterDans : exception controlee ---

  @Test
  void testMonterDansNull() {
    PassagerStandard p = creerPassager();

    UsagerInvalideException e =
        assertThrows(UsagerInvalideException.class, () -> p.monterDans(null));
    assertSame(p, e.quelUsager);
    assertNull(e.quelTransport);
  }

  // conversion de type : ce transport n'est pas un Bus
  @Test
  void testMonterDansPasUnBus() {
    PassagerStandard p = creerPassager();
    FauxTransport t = new FauxTransport();

    UsagerInvalideException e =
        assertThrows(UsagerInvalideException.class, () -> p.monterDans(t));
    assertSame(t, e.quelTransport);
    assertTrue(p.estDehors());
  }

  @Test
  void testMonterDansDejaDedans() {
    PassagerStandard p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceAssise();

    UsagerInvalideException e =
        assertThrows(UsagerInvalideException.class, () -> p.monterDans(bus));
    assertSame(p, e.quelUsager);
    assertSame(bus, e.quelTransport);
    assertEquals("???", bus.message);
  }

  // le bus leve une exception non controlee -> on recoit l'exception controlee
  @Test
  void testMonterDansBusEnErreur() {
    PassagerStandard p = creerPassager();
    FauxBusException bus = new FauxBusException();

    assertThrows(UsagerInvalideException.class, () -> p.monterDans(bus));
    assertEquals(":demanderPlaceAssise:", bus.message);
    assertTrue(p.estDehors());
  }
}
