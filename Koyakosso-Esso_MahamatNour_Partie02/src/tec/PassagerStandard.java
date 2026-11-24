package tec;

/**
 * Un passager "standard" : à la montée il cherche d'abord une place assise,
 * sinon une place debout. A chaque arrêt il regarde s'il est arrivé à
 * sa destination pour sortir.
 * <p>
 * Son état (assis, debout, dehors) est représenté par une instance
 * de EtatPassager.
 * <p>
 * Première itération : version minimale, les corps des méthodes sont vides.
 *
 * @author Japhet KOYAKOSSO-ESSO
 * @author Yassir MAHAMAT NOUR
 */
public class PassagerStandard implements Usager, Passager {

  /**
   * Construit un passager standard. Au départ il est dehors.
   *
   * @param nom         le nom du passager.
   * @param destination le numéro de l'arrêt où il veut descendre.
   */
  public PassagerStandard(String nom, int destination) {
  }

  /**
   * Fournit le nom du passager.
   *
   * @return le nom donné à la construction.
   */
  public String nom() {
    return null;
  }

  /**
   * Le passager est-il hors du bus ?
   *
   * @return vrai si le passager est dehors.
   */
  public boolean estDehors() {
    return false;
  }

  /**
   * Le passager est-il assis dans le bus ?
   *
   * @return vrai si le passager est assis.
   */
  public boolean estAssis() {
    return false;
  }

  /**
   * Le passager est-il debout dans le bus ?
   *
   * @return vrai si le passager est debout.
   */
  public boolean estDebout() {
    return false;
  }

  /**
   * Le passager passe dehors. Appelée par le bus.
   */
  public void accepterSortie() {
  }

  /**
   * Le passager passe assis. Appelée par le bus.
   */
  public void accepterPlaceAssise() {
  }

  /**
   * Le passager passe debout. Appelée par le bus.
   */
  public void accepterPlaceDebout() {
  }

  /**
   * Appelée par le bus à chaque arrêt : le passager standard
   * demande à sortir s'il est arrivé à sa destination.
   *
   * @param bus         le bus dans lequel se trouve le passager.
   * @param numeroArret le numéro de l'arrêt.
   */
  public void nouvelArret(Bus bus, int numeroArret) {
  }

  /**
   * Montée dans un transport : le passager demande d'abord une place assise,
   * et s'il est toujours dehors il demande une place debout.
   *
   * @param t le transport dans lequel il veut monter.
   * @throws UsagerInvalideException si l'état du passager n'est pas cohérent.
   */
  public void monterDans(Transport t) throws UsagerInvalideException {
  }
}
