package jauge;

public class JaugeDistance implements IJauge {
    private long distanceMin;
    private long distanceMax;

    public JaugeDistance(long vigieMin, long vigieMax, long depart) {
        distanceMin = depart - vigieMin;
        distanceMax = vigieMax - depart;
    }

    public boolean estRouge() {
        return distanceMax <= 0;
    }

    public boolean estVert() {
        return distanceMin > 0 && distanceMax > 0;
    }

    public boolean estBleu() {
        return distanceMin <= 0;
    }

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
