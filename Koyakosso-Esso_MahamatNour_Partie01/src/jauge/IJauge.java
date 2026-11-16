package jauge;

// Ce que toutes nos jauges doivent savoir faire
public interface IJauge {

    // vrai si niveau >= vigieMax
    boolean estRouge();

    // vrai si vigieMin < niveau < vigieMax
    boolean estVert();

    // vrai si niveau <= vigieMin
    boolean estBleu();

    // augmente le niveau d'une unite
    void incrementer();

    // diminue le niveau d'une unite
    void decrementer();
}
