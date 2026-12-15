package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests specifiques au PassagerStresse.
 * Les tests communs sont herites de PassagerAbstraitTest.
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
class PassagerStresseTest extends PassagerAbstraitTest {

  @Override
  protected PassagerAbstrait creerPassager(String nom, int destination) {
    return new PassagerStresse(nom, destination);
  }

  @Test
  void testInstanciationDestination() {
    PassagerStresse p = new PassagerStresse(7);

    assertEquals("PassagerStresse7", p.nom());
    assertTrue(p.estDehors());
  }

  // bus vide : assis
  @Test
  void testChoixPlaceMonteeBusVide() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();

    p.choixPlaceMontee(bus);

    assertEquals(":demanderPlaceAssise:", bus.message);
    assertTrue(p.estAssis());
  }

  // que des places debout : assis ou rien, donc il reste dehors
  @Test
  void testChoixPlaceMonteeBusDebout() {
    PassagerAbstrait p = creerPassager();
    FauxBusDebout bus = new FauxBusDebout();

    p.choixPlaceMontee(bus);

    assertEquals(":demanderPlaceAssise:", bus.message);
    assertTrue(p.estDehors());
  }

  // a plus de 3 arrets de sa destination : il reste assis
  @Test
  void testChoixChangerPlaceLoin() {
    PassagerAbstrait p = creerPassager("Kaylee", 10);
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceAssise();

    p.choixChangerPlace(bus, 6);

    assertEquals("???", bus.message);
    assertTrue(p.estAssis());
  }

  // a 3 arrets de sa destination : il demande une place debout
  @Test
  void testChoixChangerPlaceTroisArrets() {
    PassagerAbstrait p = creerPassager("Kaylee", 10);
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceAssise();

    p.choixChangerPlace(bus, 7);

    assertEquals(":demanderChangerEnDebout:", bus.message);
    assertTrue(p.estDebout());
  }

  // deja debout : il ne redemande rien
  @Test
  void testChoixChangerPlaceDejaDebout() {
    PassagerAbstrait p = creerPassager("Kaylee", 10);
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceDebout();

    p.choixChangerPlace(bus, 8);

    assertEquals("???", bus.message);
    assertTrue(p.estDebout());
  }

  // pas de place debout : il reste assis
  @Test
  void testChoixChangerPlacePasDePlaceDebout() {
    PassagerAbstrait p = creerPassager("Kaylee", 10);
    FauxBusAssis bus = new FauxBusAssis();
    p.accepterPlaceAssise();

    p.choixChangerPlace(bus, 9);

    assertEquals(":demanderChangerEnDebout:", bus.message);
    assertTrue(p.estAssis());
  }
}
