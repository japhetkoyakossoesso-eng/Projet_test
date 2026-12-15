package tec;

/**
 * Seule classe publique du paquetage (avec les interfaces Usager, Transport
 * et l'exception). Le client cree ses objets ici, comme ca il ne voit que
 * les types Usager et Transport.
 * <p>
 * Partie 4 : solution au probleme de portee. Les methodes d'une interface
 * sont toujours publiques, donc si Autobus et PassagerStandard sont publiques
 * le client peut appeler les methodes de Bus et Passager.
 * <p>
 * Partie 5 : ajout des passagers stresse et lunatique.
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

  /**
   * Partie 5 : passager stresse (assis ou rien, debout a 3 arrets de la fin).
   * @param nom nom du passager
   * @param destination arret de destination
   * @return un passager stresse vu comme un Usager
   */
  public static Usager fairePassagerStresse(String nom, int destination) {
    return new PassagerStresse(nom, destination);
  }

  public static Usager fairePassagerStresse(int destination) {
    return new PassagerStresse(destination);
  }

  /**
   * Partie 5 : passager lunatique (debout ou rien, change de place a chaque arret).
   * @param nom nom du passager
   * @param destination arret de destination
   * @return un passager lunatique vu comme un Usager
   */
  public static Usager fairePassagerLunatique(String nom, int destination) {
    return new PassagerLunatique(nom, destination);
  }

  public static Usager fairePassagerLunatique(int destination) {
    return new PassagerLunatique(destination);
  }
}
