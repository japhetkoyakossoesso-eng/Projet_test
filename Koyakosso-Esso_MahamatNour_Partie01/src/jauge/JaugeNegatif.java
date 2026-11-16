package jauge;

// Les valeurs sont stockees avec le signe inverse (100 -> -100),
// donc toutes les comparaisons sont a l'envers
public class JaugeNegatif implements IJauge {

    private final long min;   // = -vigieMin
    private final long max;   // = -vigieMax
    private long niveau;      // = -depart

    public JaugeNegatif(long vigieMin, long vigieMax, long depart) {
        min = -vigieMin;
        max = -vigieMax;
        niveau = -depart;
    }

    public boolean estRouge() {
        return niveau <= max;
    }

    public boolean estVert() {
        return niveau < min && niveau > max;
    }

    public boolean estBleu() {
        return niveau >= min;
    }

    // le vrai niveau monte, donc la valeur stockee descend
    public void incrementer() {
        niveau--;
    }

    public void decrementer() {
        niveau++;
    }

    @Override
    public String toString() {
        return "<" + (-niveau) + " [" + (-min) + "," + (-max) + "]>";
    }
}
