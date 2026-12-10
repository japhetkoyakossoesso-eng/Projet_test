package tec;

/**
 * Seule classe publique du paquetage (avec les interfaces Usager, Transport
 * et l'exception). Le client cree ses objets ici, comme ca il ne voit que
 * les types Usager et Transport.
 * <p>
 * Partie 4 : solution au probleme de portee. Les methodes d'une interface
 * sont toujours publiques, donc si Autobus et PassagerStandard sont publiques
 * le client peut appeler les methodes de Bus et Passager.
 *
 * @author Japhet KOYAKOSSO-ESSO
 * @author Yassir MAHAMAT NOUR
 */
public final class FabriqueTec {

  // pas d'instance, que des methodes static
  private FabriqueTec() {
  }

  /**
   * @param nbPlaceAssise nombre de places assises
   * @param nbPlaceDebout nombre de places debout
   * @return un autobus vu comme un Transport
   * @throws IllegalArgumentException si un nombre de places est negatif
   */
  public static Transport faireAutobus(int nbPlaceAssise, int nbPlaceDebout) {
    return new Autobus(nbPlaceAssise, nbPlaceDebout);
  }

  /**
   * @param nbPlace nombre de places assises et nombre de places debout
   * @return un autobus vu comme un Transport
   */
  public static Transport faireAutobus(int nbPlace) {
    return new Autobus(nbPlace);
  }

  /**
   * @param nom nom du passager
   * @param destination arret de destination
   * @return un passager standard vu comme un Usager
   * @throws IllegalArgumentException si le nom est vide ou la destination &lt;= 0
   */
  public static Usager fairePassagerStandard(String nom, int destination) {
    return new PassagerStandard(nom, destination);
  }

  /**
   * @param destination arret de destination
   * @return un passager standard nomme "PassagerStandard" + destination
   */
  public static Usager fairePassagerStandard(int destination) {
    return new PassagerStandard(destination);
  }
}
