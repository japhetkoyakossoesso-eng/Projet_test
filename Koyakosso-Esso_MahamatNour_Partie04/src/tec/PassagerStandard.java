package tec;

/**
 * Passager standard : il demande une place assise, sinon debout.
 * Il descend a son arret de destination.
 * <p>
 * Partie 4 : la classe n'est plus publique, le client passe par FabriqueTec.
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
class PassagerStandard implements Usager, Passager {

  private final String nom;
  private final int destination;
  private EtatPassager etat;

  /**
   * Au depart le passager est dehors.
   * @param nom nom du passager
   * @param destination arret ou il descend
   * @throws IllegalArgumentException si le nom est vide ou la destination &lt;= 0
   */
  PassagerStandard(String nom, int destination) {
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
   * Partie 4 : le nom est "PassagerStandard" + destination.
   * On appelle l'autre constructeur avec this(...) pour ne pas recopier le code.
   * @param destination arret ou il descend
   */
  PassagerStandard(int destination) {
    this(PassagerStandard.class.getSimpleName() + destination, destination);
  }

  public String nom() {
    return nom;
  }

  public boolean estDehors() {
    return etat.estExterieur();
  }

  public boolean estAssis() {
    return etat.estAssis();
  }

  public boolean estDebout() {
    return etat.estDebout();
  }

  // EtatPassager est constant donc on cree un nouvel etat a chaque fois
  public void accepterSortie() {
    if (estDehors()) {
      throw new IllegalStateException(nom + " est deja dehors");
    }
    etat = new EtatPassager(EtatPassager.Etat.DEHORS);
  }

  public void accepterPlaceAssise() {
    if (estAssis()) {
      throw new IllegalStateException(nom + " est deja assis");
    }
    etat = new EtatPassager(EtatPassager.Etat.ASSIS);
  }

  public void accepterPlaceDebout() {
    if (estDebout()) {
      throw new IllegalStateException(nom + " est deja debout");
    }
    etat = new EtatPassager(EtatPassager.Etat.DEBOUT);
  }

  /**
   * Appelee par le bus a chaque arret.
   * Si c'est sa destination, le passager demande a sortir.
   * @throws IllegalArgumentException si le bus est null
   * @throws IllegalStateException si le passager est dehors ou a depasse sa destination
   */
  public void nouvelArret(Bus bus, int numeroArret) {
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
    }
  }

  /**
   * Demande une place assise, et si on est encore dehors une place debout.
   * Les erreurs non controlees sont transformees en UsagerInvalideException.
   * @throws UsagerInvalideException si le passager n'est pas dehors,
   *         si t est null ou si t n'est pas un bus
   */
  public void monterDans(Transport t) throws UsagerInvalideException {
    try {
      if (t == null) {
        throw new IllegalArgumentException("transport null");
      }
      if (!estDehors()) {
        throw new IllegalStateException(nom + " est deja dans un transport");
      }
      // ClassCastException si t n'est pas un Bus
      Bus b = (Bus) t;

      b.demanderPlaceAssise(this);
      if (estDehors()) {
        b.demanderPlaceDebout(this);
      }
    } catch (RuntimeException e) {
      // on remplace par l'exception controlee de la spec
      throw new UsagerInvalideException(e.getMessage(), this, t);
    }
  }

  // ex : "Kaylee assis"
  @Override
  public String toString() {
    String s = "dehors";
    if (estAssis()) {
      s = "assis";
    } else if (estDebout()) {
      s = "debout";
    }
    return nom + " " + s;
  }
}
