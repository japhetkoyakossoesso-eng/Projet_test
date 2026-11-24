package tec;

import org.junit.jupiter.api.Test;

/**
 * Tests du développeur pour PassagerStandard.
 * <p>
 * Première itération : on pose seulement les méthodes de test, les corps
 * sont vides. Elles seront écrites quand on aura un faux bus (objet faussaire)
 * pour tester sans le vrai code de Autobus.
 *
 * @author Japhet KOYAKOSSO-ESSO
 * @author Yassir MAHAMAT NOUR
 */
class PassagerStandardTest {

  /**
   * Après la construction, le passager a le bon nom et il est dehors.
   */
  @Test
  void testInstanciation() {
  }

  /**
   * accepterPlaceAssise(), accepterPlaceDebout() et accepterSortie()
   * changent bien l'état du passager.
   */
  @Test
  void testGestionEtat() {
  }

  /**
   * monterDans() : s'il y a une place assise, le passager demande
   * une place assise et ne demande pas de place debout.
   */
  @Test
  void testMonterDansAvecPlaceAssise() {
  }

  /**
   * monterDans() : sans place assise, le passager demande
   * ensuite une place debout.
   */
  @Test
  void testMonterDansSansPlaceAssise() {
  }

  /**
   * nouvelArret() : le passager demande à sortir quand le numéro
   * d'arrêt est égal à sa destination, et pas avant.
   */
  @Test
  void testNouvelArret() {
  }
}
