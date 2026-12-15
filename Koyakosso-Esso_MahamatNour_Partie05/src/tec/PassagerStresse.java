package tec;

/**
 * Passager stresse.
 * <ul>
 * <li>a la montee : une place assise ou rien ;</li>
 * <li>a partir de trois arrets de sa destination : demande une place debout.</li>
 * </ul>
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
final class PassagerStresse extends PassagerAbstrait {

  /**
   * @param nom nom du passager
   * @param destination arret ou il descend
   * @throws IllegalArgumentException si le nom est vide ou la destination &lt;= 0
   */
  PassagerStresse(String nom, int destination) {
    super(nom, destination);
  }

  /**
   * Le nom est "PassagerStresse" + destination.
   * @param destination arret ou il descend
   */
  PassagerStresse(int destination) {
    this("PassagerStresse" + destination, destination);
  }

  // assis ou rien : s'il n'y a pas de place il reste dehors
  @Override
  protected void choixPlaceMontee(Bus b) {
    b.demanderPlaceAssise(this);
  }

  // a 3 arrets (ou moins) de sa destination il se met debout
  @Override
  protected void choixChangerPlace(Bus b, int arret) {
    if (destination() - arret <= 3 && estAssis()) {
      b.demanderChangerEnDebout(this);
    }
  }
}
