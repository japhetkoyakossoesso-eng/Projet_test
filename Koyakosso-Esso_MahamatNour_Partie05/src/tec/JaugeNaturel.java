package tec;

/**
 * Une jauge avec un niveau entier et un intervalle de vigie [min, max].
 * Dans Autobus elle sert à compter les places assises et debout.
 * <p>
 * Classe privée au paquetage tec (reprise de la partie 1).
 *
 * @author Yassir MAHAMAT NOUR
 */
class JaugeNaturel {
  private final long min;
  private final long max;
  private long niveau;

  /**
   * Construit une instance en précisant la valeur de départ de la jauge
   * et l'intervalle de vigie.
   *
   * @param vigieMin valeur minimale de l'intervalle de vigie.
   * @param vigieMax valeur maximale de l'intervalle de vigie.
   * @param depart   valeur initiale de la jauge.
   * @throws IllegalArgumentException si vigieMin &gt;= vigieMax.
   */
  JaugeNaturel(long vigieMin, long vigieMax, long depart) {
    // partie 4 : sinon la jauge est bleue et rouge en meme temps
    if (vigieMin >= vigieMax) {
      throw new IllegalArgumentException("vigieMin doit etre < vigieMax");
    }
    min = vigieMin;
    max = vigieMax;
    niveau = depart;
  }

  /**
   * L'état de la jauge est-il rouge ?
   *
   * @return vrai si niveau &gt;= vigieMax.
   */
  boolean estRouge() {
    return niveau >= max;
  }

  /**
   * L'état de la jauge est-il vert ?
   *
   * @return vrai si niveau appartient à ]vigieMin, vigieMax[.
   */
  boolean estVert() {
    return niveau > min && niveau < max;
  }

  /**
   * L'état de la jauge est-il bleu ?
   *
   * @return vrai si niveau &lt;= vigieMin.
   */
  boolean estBleu() {
    return niveau <= min;
  }

  /**
   * Incrémente la valeur du niveau d'une unité.
   * L'état peut devenir supérieur à vigieMax.
   */
  void incrementer() {
    niveau++;
  }

  /**
   * Décrémente la valeur du niveau d'une unité.
   * L'état peut devenir inférieur à vigieMin.
   */
  void decrementer() {
    niveau--;
  }

  /**
   * Chaîne de caractères pour le débogage.
   *
   * @return par exemple "&lt;-7 [-456,23]&gt;".
   */
  @Override
  public String toString() {
    return "<" + niveau + " [" + min + "," + max + "]>";
  }
}
