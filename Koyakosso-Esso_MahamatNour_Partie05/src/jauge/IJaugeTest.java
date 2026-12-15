package jauge;

public interface IJaugeTest {
    IJauge creerJauge(long vigieMin, long vigieMax, long depart);

    void setUp() throws Exception;

    void tearDown() throws Exception;

    void testDansIntervalle();

    void testInferieurIntervalle();

    void testSuperieurIntervalle();

    void testDeplacement();

    // partie 4 : testLimiteVigieMaxInferieurVigieMin et testMaxEgaleMin
    // ne sont plus dans l'interface (remplaces par testCreationNonValide
    // dans JaugeNaturelTest)
}
