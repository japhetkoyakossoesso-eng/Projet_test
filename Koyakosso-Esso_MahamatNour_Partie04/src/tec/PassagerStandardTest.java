package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests de PassagerStandard avec les faux bus du prof.
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
class PassagerStandardTest {

  PassagerStandard creerPassager() {
    return new PassagerStandard("Kaylee", 5);
  }

  // un passager neuf est dehors
  @Test
  void testInstanciation() {
    PassagerStandard p = creerPassager();

    assertEquals("Kaylee", p.nom());
    assertTrue(p.estDehors());
    assertFalse(p.estAssis());
    assertFalse(p.estDebout());
  }

  // partie 4 : deuxieme constructeur, le nom est fabrique
  @Test
  void testInstanciationDestination() {
    PassagerStandard p = new PassagerStandard(7);

    assertEquals("PassagerStandard7", p.nom());
    assertTrue(p.estDehors());
  }

  @Test
  void testAccepterPlaceAssise() {
    PassagerStandard p = creerPassager();
    p.accepterPlaceAssise();

    assertTrue(p.estAssis());
    assertFalse(p.estDebout());
    assertFalse(p.estDehors());
  }

  @Test
  void testAccepterPlaceDebout() {
    PassagerStandard p = creerPassager();
    p.accepterPlaceDebout();

    assertTrue(p.estDebout());
    assertFalse(p.estAssis());
    assertFalse(p.estDehors());
  }

  @Test
  void testAccepterSortie() {
    PassagerStandard p = creerPassager();
    p.accepterPlaceAssise();
    p.accepterSortie();

    assertTrue(p.estDehors());
    assertFalse(p.estAssis());
    assertFalse(p.estDebout());
  }

  // bus vide : il est assis
  @Test
  void testMonterDansBusVide() throws UsagerInvalideException {
    PassagerStandard p = creerPassager();
    FauxBusVide bus = new FauxBusVide();

    p.monterDans(bus);

    assertEquals(":demanderPlaceAssise:", bus.message);
    assertTrue(p.estAssis());
  }

  // que des places assises : il est assis
  @Test
  void testMonterDansBusAssis() throws UsagerInvalideException {
    PassagerStandard p = creerPassager();
    FauxBusAssis bus = new FauxBusAssis();

    p.monterDans(bus);

    assertEquals(":demanderPlaceAssise:", bus.message);
    assertTrue(p.estAssis());
  }

  // que des places debout : il finit debout
  @Test
  void testMonterDansBusDebout() throws UsagerInvalideException {
    PassagerStandard p = creerPassager();
    FauxBusDebout bus = new FauxBusDebout();

    p.monterDans(bus);

    assertEquals(":demanderPlaceDebout:", bus.message);
    assertTrue(p.estDebout());
  }

  // bus plein : il reste dehors
  @Test
  void testMonterDansBusPlein() throws UsagerInvalideException {
    PassagerStandard p = creerPassager();
    FauxBusPlein bus = new FauxBusPlein();

    p.monterDans(bus);

    assertEquals(":demanderPlaceDebout:", bus.message);
    assertTrue(p.estDehors());
  }

  // deja dans un bus : exception
  @Test
  void testMonterDansDejaDedans() {
    PassagerStandard p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceDebout();

    assertThrows(UsagerInvalideException.class, () -> p.monterDans(bus));
    assertEquals("???", bus.message);
  }

  // pas encore sa destination
  @Test
  void testNouvelArretAvantDestination() {
    PassagerStandard p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceAssise();

    p.nouvelArret(bus, 4);

    assertEquals("???", bus.message);
    assertTrue(p.estAssis());
  }

  // sa destination : il sort
  @Test
  void testNouvelArretDestination() {
    PassagerStandard p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceDebout();

    p.nouvelArret(bus, 5);

    assertEquals(":demanderSortie:", bus.message);
    assertTrue(p.estDehors());
  }

  @Test
  void testToString() {
    PassagerStandard p = creerPassager();
    assertEquals("Kaylee dehors", p.toString());

    p.accepterPlaceAssise();
    assertEquals("Kaylee assis", p.toString());

    p.accepterPlaceDebout();
    assertEquals("Kaylee debout", p.toString());
  }
}
