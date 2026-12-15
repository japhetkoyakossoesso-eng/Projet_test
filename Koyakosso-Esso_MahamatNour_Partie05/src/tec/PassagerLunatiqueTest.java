package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests specifiques au PassagerLunatique.
 * Les tests communs sont herites de PassagerAbstraitTest.
 *
 * @author Yassir MAHAMAT NOUR
 */
class PassagerLunatiqueTest extends PassagerAbstraitTest {

  @Override
  protected PassagerAbstrait creerPassager(String nom, int destination) {
    return new PassagerLunatique(nom, destination);
  }

  @Test
  void testInstanciationDestination() {
    PassagerLunatique p = new PassagerLunatique(7);

    assertEquals("PassagerLunatique7", p.nom());
    assertTrue(p.estDehors());
  }

  // bus vide : debout (il ne demande jamais assis)
  @Test
  void testChoixPlaceMonteeBusVide() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();

    p.choixPlaceMontee(bus);

    assertEquals(":demanderPlaceDebout:", bus.message);
    assertTrue(p.estDebout());
  }

  // que des places assises : debout ou rien, donc il reste dehors
  @Test
  void testChoixPlaceMonteeBusAssis() {
    PassagerAbstrait p = creerPassager();
    FauxBusAssis bus = new FauxBusAssis();

    p.choixPlaceMontee(bus);

    assertEquals(":demanderPlaceDebout:", bus.message);
    assertTrue(p.estDehors());
  }

  // il passe de debout a assis
  @Test
  void testChoixChangerPlaceDebout() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceDebout();

    p.choixChangerPlace(bus, 1);

    assertEquals(":demanderChangerEnAssis:", bus.message);
    assertTrue(p.estAssis());
  }

  // il passe de assis a debout
  @Test
  void testChoixChangerPlaceAssis() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceAssise();

    p.choixChangerPlace(bus, 2);

    assertEquals(":demanderChangerEnDebout:", bus.message);
    assertTrue(p.estDebout());
  }

  // il change a chaque arret (en passant par nouvelArret)
  @Test
  void testNouvelArretChangeAChaqueArret() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceDebout();

    p.nouvelArret(bus, 1);
    assertTrue(p.estAssis());
    p.nouvelArret(bus, 2);
    assertTrue(p.estDebout());
    p.nouvelArret(bus, 3);
    assertTrue(p.estAssis());
  }
}
