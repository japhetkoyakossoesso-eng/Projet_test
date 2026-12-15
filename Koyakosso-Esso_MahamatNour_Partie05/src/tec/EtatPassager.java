package tec;

/**
 * Cette classe représente l'état d'un passager dans un transport.
 * Il y a un état à l'extérieur du transport (dehors) et deux états à
 * l'intérieur (assis, debout).
 * <p>
 * Les instances de cette classe sont des objets constants.
 * <p>
 * Classe privée au paquetage tec (reprise de la partie 1).
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
class EtatPassager {
  /**
   * Définit les trois états possibles d'un passager dans un transport.
   */
  enum Etat {/** passager assis à l'intérieur */  ASSIS,
             /** passager debout à l'intérieur */ DEBOUT,
             /** passager à l'extérieur */        DEHORS};

  private final Etat monEtat;

  /**
   * Construit une instance en précisant l'état du passager.
   *
   * @param e  valeur de l'état.
   * @throws IllegalArgumentException si e est null.
   */
  EtatPassager(Etat e) {
    // partie 4 : un etat null n'a pas de sens
    if (e == null) {
      throw new IllegalArgumentException("etat null");
    }
    monEtat = e;
  }

  /**
   * Le passager est-il à l'extérieur du transport ?
   *
   * @return vrai si instanciation avec DEHORS.
   */
  boolean estExterieur() {
    return monEtat == Etat.DEHORS;
  }

  /**
   * Le passager est-il assis à l'intérieur du transport ?
   *
   * @return vrai si instanciation avec ASSIS.
   */
  boolean estAssis() {
    return monEtat == Etat.ASSIS;
  }

  /**
   * Le passager est-il debout à l'intérieur du transport ?
   *
   * @return vrai si instanciation avec DEBOUT.
   */
  boolean estDebout() {
    return monEtat == Etat.DEBOUT;
  }

  /**
   * Le passager est-il à l'intérieur du transport ?
   *
   * @return vrai si instanciation avec ASSIS ou DEBOUT.
   */
  boolean estInterieur() {
    return !estExterieur();
  }

  /**
   * Chaîne de caractères pour le débogage.
   *
   * @return l'état entre chevrons, par exemple "&lt;ASSIS&gt;".
   */
  @Override
  public String toString() {
    return "<" + monEtat + ">";
  }
}
