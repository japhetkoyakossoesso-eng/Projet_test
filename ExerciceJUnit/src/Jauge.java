public class Jauge {
    private final long min, max;
    private long valeur;

    public Jauge(long min, long max, long valeur) {
        if (min > max) throw new IllegalArgumentException("min > max");
        this.min = min;
        this.max = max;
        this.valeur = Math.max(min, Math.min(max, valeur)); // ramenée dans [min, max]
    }

    public long getValue()      { return valeur; }
    public boolean estBleu()    { return valeur <= min; }
    public boolean estRouge()   { return valeur >= max; }
    public boolean estVert()    { return valeur > min && valeur < max; }
    public void incrementer()   { if (valeur < max) valeur++; }
    public void decrementer()   { if (valeur > min) valeur--; }
}