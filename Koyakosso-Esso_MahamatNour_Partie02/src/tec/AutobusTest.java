package tec;

import org.junit.jupiter.api.Test;

/**
 * Tests du développeur pour Autobus.
 * <p>
 * Première itération : on pose seulement les méthodes de test, les corps
 * sont vides. Elles seront écrites quand on aura un faux passager
 * (objet faussaire) pour tester sans le vrai code de PassagerStandard.
 *
 * @author Japhet KOYAKOSSO-ESSO
 * @author Yassir MAHAMAT NOUR
 */
class AutobusTest {

  /**
   * Un bus neuf a des places assises et debout si ses maximums sont &gt; 0.
   */
  @Test
  void testInstanciation() {
  }

  /**
   * demanderPlaceAssise() : s'il reste une place, le passager reçoit
   * accepterPlaceAssise(), sinon rien ne se passe.
   */
  @Test
  void testDemanderPlaceAssise() {
  }

  /**
   * demanderPlaceDebout() : s'il reste une place, le passager reçoit
   * accepterPlaceDebout(), sinon rien ne se passe.
   */
  @Test
  void testDemanderPlaceDebout() {
  }

  /**
   * demanderChangerEnAssis() et demanderChangerEnDebout() :
   * le passager change de place et les compteurs suivent.
   */
  @Test
  void testChangerDePlace() {
  }

  /**
   * demanderSortie() : le passager reçoit accepterSortie()
   * et sa place est libérée.
   */
  @Test
  void testDemanderSortie() {
  }

  /**
   * allerArretSuivant() : chaque passager présent reçoit nouvelArret()
   * avec le bon numéro d'arrêt.
   */
  @Test
  void testAllerArretSuivant() {
  }
}
