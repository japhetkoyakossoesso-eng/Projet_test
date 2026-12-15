package tec;

/**
 * Passager standard.
 * <ul>
 * <li>a la montee : prefere s'asseoir s'il y a de la place, sinon debout ;</li>
 * <li>au dernier arret avant sa destination : s'il est assis il se met debout.</li>
 * </ul>
 * Partie 5 : tout le code commun est dans PassagerAbstrait.
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
final class PassagerStandard extends PassagerAbstrait {

  /**
   * @param nom nom du passager
   * @param destination arret ou il descend
   * @throws IllegalArgumentException si le nom est vide ou la destination &lt;= 0
   */
  PassagerStandard(String nom, int destination) {
    super(nom, destination);
  }

  /**
   * Le nom est "PassagerStandard" + destination.
   * @param destination arret ou il descend
   */
  PassagerStandard(int destination) {
    this("PassagerStandard" + destination, destination);
  }

  // assis si possible, sinon debout
  @Override
  protected void choixPlaceMontee(Bus b) {
    b.demanderPlaceAssise(this);
    if (estDehors()) {
      b.demanderPlaceDebout(this);
    }
  }

  // juste avant sa destination il se leve pour se preparer a sortir
  @Override
  protected void choixChangerPlace(Bus b, int arret) {
    if (arret == destination() - 1 && estAssis()) {
      b.demanderChangerEnDebout(this);
    }
  }
}
