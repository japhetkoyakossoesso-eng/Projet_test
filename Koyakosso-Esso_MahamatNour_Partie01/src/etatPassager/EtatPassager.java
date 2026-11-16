package etatPassager;

public class EtatPassager implements IEtatPassager {
  public enum Etat { ASSIS, DEBOUT, DEHORS };

  private final Etat monEtat;

  public EtatPassager(Etat e) {
    monEtat = e;
  }

  public boolean estExterieur() {
    return monEtat == Etat.DEHORS;
  }

  public boolean estAssis() {
    return monEtat == Etat.ASSIS;
  }

  public boolean estDebout() {
    return monEtat == Etat.DEBOUT;
  }

  public boolean estInterieur() {
    return !estExterieur();
  }

  @Override
  public String toString() {
    return "<" + monEtat + ">";
  }
}
