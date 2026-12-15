package tec;

/**
 * Passager lunatique.
 * <ul>
 * <li>a la montee : une place debout ou rien ;</li>
 * <li>a chaque arret : change de place (assis ou debout).</li>
 * </ul>
 *
 * @author Yassir MAHAMAT NOUR
 */
final class PassagerLunatique extends PassagerAbstrait {

  /**
   * @param nom nom du passager
   * @param destination arret ou il descend
   * @throws IllegalArgumentException si le nom est vide ou la destination &lt;= 0
   */
  PassagerLunatique(String nom, int destination) {
    super(nom, destination);
  }

  /**
   * Le nom est "PassagerLunatique" + destination.
   * @param destination arret ou il descend
   */
  PassagerLunatique(int destination) {
    this("PassagerLunatique" + destination, destination);
  }

  // debout ou rien
  @Override
  protected void choixPlaceMontee(Bus b) {
    b.demanderPlaceDebout(this);
  }

  // il change a chaque arret
  @Override
  protected void choixChangerPlace(Bus b, int arret) {
    if (estAssis()) {
      b.demanderChangerEnDebout(this);
    } else {
      b.demanderChangerEnAssis(this);
    }
  }
}
