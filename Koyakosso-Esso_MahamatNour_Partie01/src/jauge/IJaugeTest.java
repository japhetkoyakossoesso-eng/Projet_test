package jauge;

public interface IJaugeTest {
    IJauge creerJauge(long vigieMin, long vigieMax, long depart);

    void setUp() throws Exception;

    void tearDown() throws Exception;

    void testDansIntervalle();

    void testInferieurIntervalle();

    void testSuperieurIntervalle();

    void testDeplacement();

    void testLimiteVigieMaxInferieurVigieMin();

    void testMaxEgaleMin();
}
