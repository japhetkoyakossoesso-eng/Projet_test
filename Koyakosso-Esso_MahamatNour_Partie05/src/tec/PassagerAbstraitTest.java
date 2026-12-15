package tec;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Partie 5 : tests valables pour tous les caracteres de passager.
 * Ils verifient le code de PassagerAbstrait.
 * <p>
 * creerPassager() est une methode de fabrication (factory method) :
 * chaque sous-classe de test cree le bon caractere.
 * Ici on ne connait pas le caractere, donc pour monterDans() on verifie
 * seulement que le bus a ete appele (message different de "???").
 *
 * @author Japhet KOYAKOSSO-ESSO
 * @author Yassir MAHAMAT NOUR
 */
abstract class PassagerAbstraitTest {

  protected abstract PassagerAbstrait creerPassager(String nom, int destination);

  PassagerAbstrait creerPassager() {
    return creerPassager("Kaylee", 5);
  }

  // un passager neuf est dehors
  @Test
  void testInstanciation() {
    PassagerAbstrait p = creerPassager();

    assertEquals("Kaylee", p.nom());
    assertTrue(p.estDehors());
    assertFalse(p.estAssis());
    assertFalse(p.estDebout());
  }

  @Test
  void testAccepterPlaceAssise() {
    PassagerAbstrait p = creerPassager();
    p.accepterPlaceAssise();

    assertTrue(p.estAssis());
    assertFalse(p.estDebout());
    assertFalse(p.estDehors());
  }

  @Test
  void testAccepterPlaceDebout() {
    PassagerAbstrait p = creerPassager();
    p.accepterPlaceDebout();

    assertTrue(p.estDebout());
    assertFalse(p.estAssis());
    assertFalse(p.estDehors());
  }

  @Test
  void testAccepterSortie() {
    PassagerAbstrait p = creerPassager();
    p.accepterPlaceAssise();
    p.accepterSortie();

    assertTrue(p.estDehors());
    assertFalse(p.estAssis());
    assertFalse(p.estDebout());
  }

  @Test
  void testToString() {
    PassagerAbstrait p = creerPassager();
    assertEquals("Kaylee dehors", p.toString());

    p.accepterPlaceAssise();
    assertEquals("Kaylee assis", p.toString());

    p.accepterPlaceDebout();
    assertEquals("Kaylee debout", p.toString());
  }

  // le passager demande quelque chose au bus, on ne sait pas quoi
  @Test
  void testMonterDansDemandeAuBus() throws UsagerInvalideException {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();

    p.monterDans(bus);

    assertNotEquals("???", bus.message);
    assertFalse(p.estDehors());
  }

  // bus plein : tout le monde reste dehors
  @Test
  void testMonterDansBusPlein() throws UsagerInvalideException {
    PassagerAbstrait p = creerPassager();
    FauxBusPlein bus = new FauxBusPlein();

    p.monterDans(bus);

    assertNotEquals("???", bus.message);
    assertTrue(p.estDehors());
  }

  // a sa destination tout le monde sort, assis ou debout
  @Test
  void testNouvelArretDestination() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceDebout();

    p.nouvelArret(bus, 5);

    assertEquals(":demanderSortie:", bus.message);
    assertTrue(p.estDehors());

    p.accepterPlaceAssise();
    p.nouvelArret(bus, 5);
    assertTrue(p.estDehors());
  }

  // exceptions (reprises de PassagerStandardExceptionTest)

  @Test
  void testCreationNomNull() {
    assertThrows(IllegalArgumentException.class, () -> creerPassager(null, 5));
  }

  @Test
  void testCreationNomVide() {
    assertThrows(IllegalArgumentException.class, () -> creerPassager("", 5));
  }

  @Test
  void testCreationDestinationInvalide() {
    assertThrows(IllegalArgumentException.class, () -> creerPassager("Kaylee", 0));
    assertThrows(IllegalArgumentException.class, () -> creerPassager("Kaylee", -3));
  }

  @Test
  void testAccepterSortieDejaDehors() {
    PassagerAbstrait p = creerPassager();
    assertThrows(IllegalStateException.class, () -> p.accepterSortie());
  }

  @Test
  void testAccepterPlaceAssiseDejaAssis() {
    PassagerAbstrait p = creerPassager();
    p.accepterPlaceAssise();
    assertThrows(IllegalStateException.class, () -> p.accepterPlaceAssise());
  }

  @Test
  void testAccepterPlaceDeboutDejaDebout() {
    PassagerAbstrait p = creerPassager();
    p.accepterPlaceDebout();
    assertThrows(IllegalStateException.class, () -> p.accepterPlaceDebout());
  }

  @Test
  void testNouvelArretBusNull() {
    PassagerAbstrait p = creerPassager();
    p.accepterPlaceAssise();
    assertThrows(IllegalArgumentException.class, () -> p.nouvelArret(null, 1));
  }

  @Test
  void testNouvelArretDehors() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();

    assertThrows(IllegalStateException.class, () -> p.nouvelArret(bus, 1));
    assertEquals("???", bus.message);
  }

  // destination < numero d'arret
  @Test
  void testNouvelArretApresDestination() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceDebout();

    assertThrows(IllegalStateException.class, () -> p.nouvelArret(bus, 6));
    assertEquals("???", bus.message);
  }

  @Test
  void testMonterDansNull() {
    PassagerAbstrait p = creerPassager();

    UsagerInvalideException e =
        assertThrows(UsagerInvalideException.class, () -> p.monterDans(null));
    assertSame(p, e.quelUsager);
    assertNull(e.quelTransport);
  }

  // conversion de type : ce transport n'est pas un Bus
  @Test
  void testMonterDansPasUnBus() {
    PassagerAbstrait p = creerPassager();
    FauxTransport t = new FauxTransport();

    UsagerInvalideException e =
        assertThrows(UsagerInvalideException.class, () -> p.monterDans(t));
    assertSame(t, e.quelTransport);
    assertTrue(p.estDehors());
  }

  @Test
  void testMonterDansDejaDedans() {
    PassagerAbstrait p = creerPassager();
    FauxBusVide bus = new FauxBusVide();
    p.accepterPlaceAssise();

    UsagerInvalideException e =
        assertThrows(UsagerInvalideException.class, () -> p.monterDans(bus));
    assertSame(p, e.quelUsager);
    assertSame(bus, e.quelTransport);
    assertEquals("???", bus.message);
  }

  // le bus leve une exception non controlee, on doit recevoir l'exception controlee
  @Test
  void testMonterDansBusEnErreur() {
    PassagerAbstrait p = creerPassager();
    FauxBusException bus = new FauxBusException();

    assertThrows(UsagerInvalideException.class, () -> p.monterDans(bus));
    assertNotEquals("???", bus.message);
    assertTrue(p.estDehors());
  }
}
