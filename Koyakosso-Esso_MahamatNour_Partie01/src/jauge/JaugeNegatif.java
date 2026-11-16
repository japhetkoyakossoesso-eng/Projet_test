package jauge;

public class JaugeNegatif implements IJauge {
    private final long min;
    private final long max;
    private long niveau;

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
