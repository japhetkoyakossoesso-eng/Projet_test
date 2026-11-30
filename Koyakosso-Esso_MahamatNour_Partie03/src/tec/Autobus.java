package tec;

/**
 * Autobus avec des places assises et debout.
 * On compte les places avec deux JaugeNaturel et on garde
 * les passagers dans un tableau.
 *
 * @author Yassir MAHAMAT NOUR
 */
public class Autobus implements Transport, Bus {

  private final JaugeNaturel jaugeAssis;
  private final JaugeNaturel jaugeDebout;
  private final Passager[] passagers;
  private int numeroArret;

  /**
   * @param nbPlaceAssise nombre de places assises
   * @param nbPlaceDebout nombre de places debout
   */
  public Autobus(int nbPlaceAssise, int nbPlaceDebout) {
    // jauge rouge = plus de place
    jaugeAssis = new JaugeNaturel(0, nbPlaceAssise, 0);
    jaugeDebout = new JaugeNaturel(0, nbPlaceDebout, 0);
    passagers = new Passager[nbPlaceAssise + nbPlaceDebout];
    numeroArret = 0;
  }

  public boolean aPlaceAssise() {
    return !jaugeAssis.estRouge();
  }

  public boolean aPlaceDebout() {
    return !jaugeDebout.estRouge();
  }

  public void demanderPlaceAssise(Passager p) {
    if (aPlaceAssise()) {
      jaugeAssis.incrementer();
      ajouter(p);
      p.accepterPlaceAssise();
    }
  }

  public void demanderPlaceDebout(Passager p) {
    if (aPlaceDebout()) {
      jaugeDebout.incrementer();
      ajouter(p);
      p.accepterPlaceDebout();
    }
  }

  public void demanderChangerEnDebout(Passager p) {
    if (aPlaceDebout()) {
      jaugeAssis.decrementer();
      jaugeDebout.incrementer();
      p.accepterPlaceDebout();
    }
  }

  public void demanderChangerEnAssis(Passager p) {
    if (aPlaceAssise()) {
      jaugeDebout.decrementer();
      jaugeAssis.incrementer();
      p.accepterPlaceAssise();
    }
  }

  public void demanderSortie(Passager p) {
    // il faut regarder l'etat avant accepterSortie
    if (p.estAssis()) {
      jaugeAssis.decrementer();
    } else if (p.estDebout()) {
      jaugeDebout.decrementer();
    }
    retirer(p);
    p.accepterSortie();
  }

  public void allerArretSuivant() throws UsagerInvalideException {
    numeroArret++;
    // on parcourt une copie car un passager peut sortir pendant la boucle
    Passager[] copie = passagers.clone();
    for (Passager p : copie) {
      if (p != null) {
        p.nouvelArret(this, numeroArret);
      }
    }
  }

  // met le passager dans la premiere case vide
  private void ajouter(Passager p) {
    for (int i = 0; i < passagers.length; i++) {
      if (passagers[i] == null) {
        passagers[i] = p;
        return;
      }
    }
  }

  private void retirer(Passager p) {
    for (int i = 0; i < passagers.length; i++) {
      if (passagers[i] == p) {
        passagers[i] = null;
        return;
      }
    }
  }

  // ex : "[arret:2, assis:1, debout:1]"
  @Override
  public String toString() {
    int assis = 0;
    int debout = 0;
    for (Passager p : passagers) {
      if (p != null && p.estAssis()) {
        assis++;
      } else if (p != null && p.estDebout()) {
        debout++;
      }
    }
    return "[arret:" + numeroArret + ", assis:" + assis + ", debout:" + debout + "]";
  }
}
