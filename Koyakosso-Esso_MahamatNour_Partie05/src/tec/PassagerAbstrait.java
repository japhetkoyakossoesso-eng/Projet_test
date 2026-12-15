package tec;

/**
 * Classe de base de tous les caracteres de passager.
 * <p>
 * Partie 5 : on y met tout le code commun (nom, destination, etat,
 * verifications). Ce qui change d'un caractere a l'autre est dans les deux
 * methodes abstraites choixPlaceMontee() et choixChangerPlace().
 * <p>
 * monterDans() et nouvelArret() sont des "patrons de methode" (template method),
 * les deux methodes choix...() sont des "methodes socles" (hook method).
 *
 * @author Japhet KOYAKOSSO-ESSO
 * @author Yassir MAHAMAT NOUR
 */
abstract class PassagerAbstrait implements Usager, Passager {

  private final String nom;
  private final int destination;
  private EtatPassager etat;

  /**
   * Au depart le passager est dehors.
   * @param nom nom du passager
   * @param destination arret ou il descend
   * @throws IllegalArgumentException si le nom est vide ou la destination &lt;= 0
   */
  PassagerAbstrait(String nom, int destination) {
    if (nom == null || nom.isEmpty()) {
      throw new IllegalArgumentException("le passager doit avoir un nom");
    }
    // le premier arret est 1 (le bus fait ++ avant de prevenir)
    if (destination <= 0) {
      throw new IllegalArgumentException("destination invalide : " + destination);
    }
    this.nom = nom;
    this.destination = destination;
    etat = new EtatPassager(EtatPassager.Etat.DEHORS);
  }

  /**
   * Les sous-classes en ont besoin dans choixChangerPlace().
   * La variable reste privee, on donne juste sa valeur.
   * @return l'arret de destination
   */
  protected final int destination() {
    return destination;
  }

  public final String nom() {
    return nom;
  }

  public final boolean estDehors() {
    return etat.estExterieur();
  }

  public final boolean estAssis() {
    return etat.estAssis();
  }

  public final boolean estDebout() {
    return etat.estDebout();
  }

  // EtatPassager est constant donc on cree un nouvel etat a chaque fois
  public final void accepterSortie() {
    if (estDehors()) {
      throw new IllegalStateException(nom + " est deja dehors");
    }
    etat = new EtatPassager(EtatPassager.Etat.DEHORS);
  }

  public final void accepterPlaceAssise() {
    if (estAssis()) {
      throw new IllegalStateException(nom + " est deja assis");
    }
    etat = new EtatPassager(EtatPassager.Etat.ASSIS);
  }

  public final void accepterPlaceDebout() {
    if (estDebout()) {
      throw new IllegalStateException(nom + " est deja debout");
    }
    etat = new EtatPassager(EtatPassager.Etat.DEBOUT);
  }

  /**
   * Appelee par le bus a chaque arret.
   * Partie commune : les verifications et la sortie a la destination.
   * Sinon c'est le caractere qui decide (choixChangerPlace).
   * @throws IllegalArgumentException si le bus est null
   * @throws IllegalStateException si le passager est dehors ou a depasse sa destination
   */
  public final void nouvelArret(Bus bus, int numeroArret) {
    if (bus == null) {
      throw new IllegalArgumentException("bus null");
    }
    if (estDehors()) {
      throw new IllegalStateException(nom + " n'est pas dans le bus");
    }
    // il aurait du descendre avant (ex : monte apres sa destination)
    if (numeroArret > destination) {
      throw new IllegalStateException(nom + " a depasse sa destination "
          + destination);
    }
    if (numeroArret == destination) {
      bus.demanderSortie(this);
    } else {
      choixChangerPlace(bus, numeroArret);
    }
  }

  /**
   * Partie commune : les verifications et la conversion en Bus.
   * Le choix de la place est fait par choixPlaceMontee().
   * Les erreurs non controlees sont transformees en UsagerInvalideException.
   * @throws UsagerInvalideException si le passager n'est pas dehors,
   *         si t est null ou si t n'est pas un bus
   */
  public final void monterDans(Transport t) throws UsagerInvalideException {
    try {
      if (t == null) {
        throw new IllegalArgumentException("transport null");
      }
      if (!estDehors()) {
        throw new IllegalStateException(nom + " est deja dans un transport");
      }
      // ClassCastException si t n'est pas un Bus
      Bus b = (Bus) t;
      choixPlaceMontee(b);
    } catch (RuntimeException e) {
      // on remplace par l'exception controlee de la spec
      throw new UsagerInvalideException(e.getMessage(), this, t);
    }
  }

  /**
   * Caractere a la montee : quelle place demander au bus.
   * Le passager est dehors quand cette methode est appelee.
   * @param b le bus
   */
  protected abstract void choixPlaceMontee(Bus b);

  /**
   * Caractere a chaque arret (sauf a la destination) : changer de place ou pas.
   * Le passager est dans le bus quand cette methode est appelee.
   * @param b le bus
   * @param arret numero de l'arret
   */
  protected abstract void choixChangerPlace(Bus b, int arret);

  // ex : "Kaylee assis"
  @Override
  public final String toString() {
    String s = "dehors";
    if (estAssis()) {
      s = "assis";
    } else if (estDebout()) {
      s = "debout";
    }
    return nom + " " + s;
  }
}
