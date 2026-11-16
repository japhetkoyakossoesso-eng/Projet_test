package etatPassager;

// L'etat est une chaine : "dehors", "assis" ou "debout"
public class EtatPassagerChaine implements IEtatPassager {

    private final String monEtat;

    public EtatPassagerChaine(String e) {
        monEtat = e;
    }

    // avec des String on utilise equals() et pas ==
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
