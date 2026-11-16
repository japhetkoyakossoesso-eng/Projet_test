package etatPassager;

public class EtatPassagerChaine {
  
  public enum Etat {assis, debout, dehors};

  private final Etat monEtat;

  public EtatPassagerChaine(Etat e) {
    monEtat = e;
  }
  
  public boolean estExterieur() {
	return monEtat == Etat.dehors;
  }
  
  public boolean estAssis() {
    return monEtat == Etat.assis;
  }

  public boolean estDebout() {
    return monEtat == Etat.debout;
  }

  public boolean estInterieur() {
    return !estExterieur() ;
  }
  
  @Override
  public String toString() {
	String s;
    return "<" + monEtat + ">";
  }
}