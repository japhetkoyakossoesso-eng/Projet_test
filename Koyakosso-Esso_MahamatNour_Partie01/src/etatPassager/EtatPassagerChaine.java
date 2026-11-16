package etatPassager;

public class EtatPassagerChaine implements IEtatPassager {
    private final String monEtat;

    public EtatPassagerChaine(String e) {
        monEtat = e;
    }

    public boolean estExterieur() {
        return "dehors".equals(monEtat);
    }

    public boolean estAssis() {
        return "assis".equals(monEtat);
    }

    public boolean estDebout() {
        return "debout".equals(monEtat);
    }

    public boolean estInterieur() {
        return estAssis() || estDebout();
    }

    @Override
    public String toString() {
        return "<" + monEtat + ">";
    }
}
