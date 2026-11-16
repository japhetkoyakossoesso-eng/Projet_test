package jauge;

// On garde seulement la distance avec min et la distance avec max
public class JaugeDistance implements IJauge {

    private long distanceMin;  // niveau - vigieMin
    private long distanceMax;  // vigieMax - niveau

    public JaugeDistance(long vigieMin, long vigieMax, long depart) {
        distanceMin = depart - vigieMin;
        distanceMax = vigieMax - depart;
    }

    // rouge quand on a atteint ou depasse max
    public boolean estRouge() {
        return distanceMax <= 0;
    }

    public boolean estVert() {
        return distanceMin > 0 && distanceMax > 0;
    }

    // bleu quand on est sur min ou en dessous
    public boolean estBleu() {
        return distanceMin <= 0;
    }

    // on monte : on s'eloigne de min et on se rapproche de max
    public void incrementer() {
        distanceMin++;
        distanceMax--;
    }

    public void decrementer() {
        distanceMin--;
        distanceMax++;
    }

    @Override
    public String toString() {
        return "<distance min=" + distanceMin + ", distance max=" + distanceMax + ">";
    }
}
