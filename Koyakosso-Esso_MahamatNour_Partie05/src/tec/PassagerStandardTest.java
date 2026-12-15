package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests specifiques au PassagerStandard (avec les faux bus du prof).
 * Les tests communs sont herites de PassagerAbstraitTest.
 * On appelle directement choixPlaceMontee() / choixChangerPlace() :
 * ici on teste le code de PassagerStandard, pas celui de PassagerAbstrait.
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
class PassagerStandardTest extends PassagerAbstraitTest {

  @Override
  protected PassagerAbstrait creerPassager(String nom, int destination) {
    return new PassagerStandard(nom, destination);
  }

  // deuxieme constructeur, le nom est fabrique
  @Test
  void testInstanciationDestination() {
    PassagerStandard p = new PassagerStandard(7);

    assertEquals("PassagerStandard7", p.nom());
    assertTrue(p.estDehors());
    assertThrows(IllegalArgumentException.class, () -> new PassagerStandard(-1));
  }

  // bus vide : il est assis
  @Test
  void testChoixPlaceMonteeBusVide() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();

    p.choixPlaceMontee(bus);

    assertEquals(":demanderPlaceAssise:", bus.message);
    assertTrue(p.estAssis());
  }

  // que des places assises : il est assis
  @Test
  void testChoixPlaceMonteeBusAssis() {
    PassagerAbstrait p = creerPassager();
    FauxBusAssis bus = new FauxBusAssis();

    p.choixPlaceMontee(bus);

    assertEquals(":demanderPlaceAssise:", bus.message);
    assertTrue(p.estAssis());
  }

  // que des places debout : il finit debout
  @Test
  void testChoixPlaceMonteeBusDebout() {
    PassagerAbstrait p = creerPassager();
    FauxBusDebout bus = new FauxBusDebout();

    p.choixPlaceMontee(bus);

    assertEquals(":demanderPlaceDebout:", bus.message);
    assertTrue(p.estDebout());
  }

  // bus plein : il a demande assis puis debout, il reste dehors
  @Test
  void testChoixPlaceMonteeBusPlein() {
    PassagerAbstrait p = creerPassager();
    FauxBusPlein bus = new FauxBusPlein();

    p.choixPlaceMontee(bus);

    assertEquals(":demanderPlaceDebout:", bus.message);
    assertTrue(p.estDehors());
  }

  // loin de sa destination (5) : il ne bouge pas
  @Test
  void testChoixChangerPlaceLoin() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceAssise();

    p.choixChangerPlace(bus, 3);

    assertEquals("???", bus.message);
    assertTrue(p.estAssis());
  }

  // dernier arret avant sa destination, assis : il se met debout
  @Test
  void testChoixChangerPlaceAvantDestinationAssis() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceAssise();

    p.choixChangerPlace(bus, 4);

    assertEquals(":demanderChangerEnDebout:", bus.message);
    assertTrue(p.estDebout());
  }

  // dernier arret avant sa destination, deja debout : rien
  @Test
  void testChoixChangerPlaceAvantDestinationDebout() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceDebout();

    p.choixChangerPlace(bus, 4);

    assertEquals("???", bus.message);
    assertTrue(p.estDebout());
  }
}
