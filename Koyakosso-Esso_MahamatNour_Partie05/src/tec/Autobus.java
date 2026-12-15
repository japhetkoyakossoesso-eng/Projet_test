package tec;

/**
 * Autobus avec des places assises et debout.
 * On compte les places avec deux JaugeNaturel et on garde
 * les passagers dans un tableau.
 * <p>
 * Partie 4 : la classe n'est plus publique, le client passe par FabriqueTec.
 *
 * @author Yassir MAHAMAT NOUR
 * @author Japhet KOYAKOSSO-ESSO
 */
class Autobus implements Transport, Bus {

  private final JaugeNaturel jaugeAssis;
  private final JaugeNaturel jaugeDebout;
  private final Passager[] passagers;
  private int numeroArret;

  /**
   * @param nbPlaceAssise nombre de places assises
   * @param nbPlaceDebout nombre de places debout
   * @throws IllegalArgumentException si un nombre de places est negatif
   */
  Autobus(int nbPlaceAssise, int nbPlaceDebout) {
    if (nbPlaceAssise < 0 || nbPlaceDebout < 0) {
      throw new IllegalArgumentException("nombre de places negatif");
    }
    // jauge rouge = plus de place
    // vigieMin = -1 car avec 0 place on aurait min = max (exception)
    jaugeAssis = new JaugeNaturel(-1, nbPlaceAssise, 0);
    jaugeDebout = new JaugeNaturel(-1, nbPlaceDebout, 0);
    passagers = new Passager[nbPlaceAssise + nbPlaceDebout];
    numeroArret = 0;
  }

  /**
   * Partie 4 : autant de places assises que debout.
   * On appelle l'autre constructeur avec this(nbPlace, nbPlace).
   * @param nbPlace nombre de places assises et nombre de places debout
   */
  Autobus(int nbPlace) {
    this(nbPlace, nbPlace);
  }

  public boolean aPlaceAssise() {
    return !jaugeAssis.estRouge();
  }

  public boolean aPlaceDebout() {
    return !jaugeDebout.estRouge();
  }

  public void demanderPlaceAssise(Passager p) {
    verifierEntree(p);
    if (aPlaceAssise()) {
      jaugeAssis.incrementer();
      ajouter(p);
      p.accepterPlaceAssise();
    }
  }

  public void demanderPlaceDebout(Passager p) {
    verifierEntree(p);
    if (aPlaceDebout()) {
      jaugeDebout.incrementer();
      ajouter(p);
      p.accepterPlaceDebout();
    }
  }

  public void demanderChangerEnDebout(Passager p) {
    verifierDansLeBus(p);
    if (!p.estAssis()) {
      throw new IllegalStateException("le passager n'est pas assis");
    }
    if (aPlaceDebout()) {
      jaugeAssis.decrementer();
      jaugeDebout.incrementer();
      p.accepterPlaceDebout();
    }
  }

  public void demanderChangerEnAssis(Passager p) {
    verifierDansLeBus(p);
    if (!p.estDebout()) {
      throw new IllegalStateException("le passager n'est pas debout");
    }
    if (aPlaceAssise()) {
      jaugeDebout.decrementer();
      jaugeAssis.incrementer();
      p.accepterPlaceAssise();
    }
  }

  public void demanderSortie(Passager p) {
    verifierDansLeBus(p);
    // il faut regarder l'etat avant accepterSortie
    if (p.estAssis()) {
      jaugeAssis.decrementer();
    } else if (p.estDebout()) {
      jaugeDebout.decrementer();
    } else {
      throw new IllegalStateException("le passager n'est ni assis ni debout");
    }
    retirer(p);
    p.accepterSortie();
  }

  /**
   * Previent chaque passager du nouvel arret.
   * @throws UsagerInvalideException si un passager leve une exception
   */
  public void allerArretSuivant() throws UsagerInvalideException {
    numeroArret++;
    // on parcourt une copie car un passager peut sortir pendant la boucle
    Passager[] copie = passagers.clone();
    for (Passager p : copie) {
      if (p != null) {
        try {
          p.nouvelArret(this, numeroArret);
        } catch (RuntimeException e) {
          // un Passager n'est pas forcement un Usager
          Usager u = null;
          if (p instanceof Usager) {
            u = (Usager) p;
          }
          throw new UsagerInvalideException(e.getMessage(), u, this);
        }
      }
    }
  }

  // pour monter : un vrai passager, dehors, et pas deja dans le bus
  private void verifierEntree(Passager p) {
    if (p == null) {
      throw new IllegalArgumentException("passager null");
    }
    if (!p.estDehors()) {
      throw new IllegalStateException("le passager n'est pas dehors");
    }
    if (contient(p)) {
      throw new IllegalStateException("le passager est deja dans le bus");
    }
  }

  private void verifierDansLeBus(Passager p) {
    if (p == null) {
      throw new IllegalArgumentException("passager null");
    }
    if (!contient(p)) {
      throw new IllegalStateException("le passager n'est pas dans ce bus");
    }
  }

  private boolean contient(Passager p) {
    for (Passager q : passagers) {
      if (q == p) {
        return true;
      }
    }
    return false;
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
