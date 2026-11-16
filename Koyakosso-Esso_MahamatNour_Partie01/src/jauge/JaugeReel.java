package jauge;

// Valeurs en float divisees par 1000
public class JaugeReel implements IJauge {

    private final float min;
    private final float max;
    private float niveau;

    public JaugeReel(float vigieMin, float vigieMax, float depart) {
        min = vigieMin / 1000f;
        max = vigieMax / 1000f;
        niveau = depart / 1000f;
    }

    public boolean estRouge() {
        return niveau >= max;
    }

    public boolean estVert() {
        return niveau > min && niveau < max;
    }

    public boolean estBleu() {
        return niveau <= min;
    }

    // 1 unite = 0.001
    public void incrementer() {
        niveau = niveau + 0.001f;
    }

    public void decrementer() {
        niveau = niveau - 0.001f;
    }

    @Override
    public String toString() {
        return "<" + niveau + " [" + min + "," + max + "]>";
    }
}
