package etatPassager;

// On ne s'interesse qu'aux passagers deja montes :
// ils sont soit assis, soit debout, jamais dehors.
public class EtatPassagerMonter implements IEtatPassager {

    public enum Etat { ASSIS, DEBOUT };

    private final Etat monEtat;

    public EtatPassagerMonter(Etat e) {
        monEtat = e;
    }

    // un passager deja monte n'est jamais dehors
    public boolean estExterieur() {
        return false;
    }

    public boolean estAssis() {
        return monEtat == Etat.ASSIS;
    }

    public boolean estDebout() {
        return monEtat == Etat.DEBOUT;
    }

    public boolean estInterieur() {
        return true;
    }

    @Override
    public String toString() {
        return "<" + monEtat + ">";
    }
}
