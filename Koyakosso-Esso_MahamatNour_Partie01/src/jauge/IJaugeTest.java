package jauge;

// Les tests que chaque classe de test de jauge doit avoir.
// Chaque classe XxxTest implemente cette interface et donne son propre creerJauge().
// Remarque : JUnit ne lit pas les annotations (@Test, @BeforeEach...) d'une interface,
// donc on les remet dans chaque classe de test.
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
