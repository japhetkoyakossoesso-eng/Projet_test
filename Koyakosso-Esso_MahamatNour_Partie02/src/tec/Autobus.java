package tec;

/**
 * Un autobus avec un nombre maximal de places assises et de places debout.
 * Les places occupées sont comptées avec deux instances de JaugeNaturel,
 * et les passagers montés sont rangés dans un tableau.
 * <p>
 * Première itération : version minimale, les corps des méthodes sont vides.
 *
 * @author Japhet KOYAKOSSO-ESSO
 * @author Yassir MAHAMAT NOUR
 */
public class Autobus implements Transport, Bus {

  /**
   * Construit un autobus vide, au départ avant le premier arrêt.
   *
   * @param nbPlaceAssise nombre maximal de places assises.
   * @param nbPlaceDebout nombre maximal de places debout.
   */
  public Autobus(int nbPlaceAssise, int nbPlaceDebout) {
  }

  /**
   * Reste-t-il une place assise libre ?
   *
   * @return vrai s'il reste une place assise.
   */
  public boolean aPlaceAssise() {
    return false;
  }

  /**
   * Reste-t-il une place debout libre ?
   *
   * @return vrai s'il reste une place debout.
   */
  public boolean aPlaceDebout() {
    return false;
  }

  /**
   * Un passager dehors demande une place assise.
   * S'il y en a une, le bus le garde et appelle p.accepterPlaceAssise().
   *
   * @param p le passager.
   */
  public void demanderPlaceAssise(Passager p) {
  }

  /**
   * Un passager dehors demande une place debout.
   * S'il y en a une, le bus le garde et appelle p.accepterPlaceDebout().
   *
   * @param p le passager.
   */
  public void demanderPlaceDebout(Passager p) {
  }

  /**
   * Un passager assis demande à passer debout.
   *
   * @param p le passager (assis).
   */
  public void demanderChangerEnDebout(Passager p) {
  }

  /**
   * Un passager debout demande à passer assis.
   *
   * @param p le passager (debout).
   */
  public void demanderChangerEnAssis(Passager p) {
  }

  /**
   * Un passager assis ou debout demande à sortir.
   * Le bus libère sa place et appelle p.accepterSortie().
   *
   * @param p le passager.
   */
  public void demanderSortie(Passager p) {
  }

  /**
   * Le bus passe à l'arrêt suivant et appelle nouvelArret()
   * sur chaque passager présent.
   *
   * @throws UsagerInvalideException si un passager a un état incohérent.
   */
  public void allerArretSuivant() throws UsagerInvalideException {
  }
}
