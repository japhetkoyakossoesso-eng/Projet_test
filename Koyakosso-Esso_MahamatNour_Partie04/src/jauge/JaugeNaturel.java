package jauge;

public class JaugeNaturel implements IJauge {
  private final long min;
  private final long max;
  private long niveau;

  /**
   * @throws IllegalArgumentException si vigieMin &gt;= vigieMax
   */
  public JaugeNaturel(long vigieMin, long vigieMax, long depart) {
    // partie 4 : l'objet serait incoherent (bleu et rouge en meme temps)
    // donc on fait echouer l'instanciation
    if (vigieMin >= vigieMax) {
      throw new IllegalArgumentException("vigieMin doit etre < vigieMax : "
          + vigieMin + " >= " + vigieMax);
    }
    min = vigieMin;
    max = vigieMax;
    niveau = depart;
  }

  public boolean estRouge() {
    return (niveau >= max);
  	}

  public boolean estVert() {
      return (niveau > min && niveau <max);
  }

  public boolean estBleu() {
    return (niveau <= min);
  }

  public void incrementer() {
    niveau++;
  }

  public void decrementer() {
    niveau--;
  }

  @Override
  public String toString() {
    return "<" + niveau + " [" + min + "," + max + "]>";
  }
}
