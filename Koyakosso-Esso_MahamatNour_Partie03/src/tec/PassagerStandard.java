package tec;

/**
 * Passager standard : il demande une place assise, sinon debout.
 * Il descend a son arret de destination.
 *
 * @author Japhet KOYAKOSSO-ESSO
 */
public class PassagerStandard implements Usager, Passager {

  private final String nom;
  private final int destination;
  private EtatPassager etat;

  /**
   * Au depart le passager est dehors.
   * @param nom nom du passager
   * @param destination arret ou il descend
   */
  public PassagerStandard(String nom, int destination) {
    this.nom = nom;
    this.destination = destination;
    etat = new EtatPassager(EtatPassager.Etat.DEHORS);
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
    etat = new EtatPassager(EtatPassager.Etat.DEHORS);
  }

  public void accepterPlaceAssise() {
    etat = new EtatPassager(EtatPassager.Etat.ASSIS);
  }

  public void accepterPlaceDebout() {
    etat = new EtatPassager(EtatPassager.Etat.DEBOUT);
  }

  /**
   * Appelee par le bus a chaque arret.
   * Si c'est sa destination, le passager demande a sortir.
   */
  public void nouvelArret(Bus bus, int numeroArret) {
    if (numeroArret == destination) {
      bus.demanderSortie(this);
    }
  }

  /**
   * Demande une place assise, et si on est encore dehors une place debout.
   * @throws UsagerInvalideException si le passager n'est pas dehors
   */
  public void monterDans(Transport t) throws UsagerInvalideException {
    if (!estDehors()) {
      throw new UsagerInvalideException(nom + " est deja dans un transport", this, t);
    }
    if (!(t instanceof Bus)) {
      throw new UsagerInvalideException("ce transport n'est pas un bus", this, t);
    }
    Bus b = (Bus) t;

    b.demanderPlaceAssise(this);
    if (estDehors()) {
      b.demanderPlaceDebout(this);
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
