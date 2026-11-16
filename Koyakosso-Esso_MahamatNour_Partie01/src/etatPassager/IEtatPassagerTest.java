package etatPassager;

// Les tests que chaque classe de test d'etat de passager doit avoir.
// Chaque classe XxxTest implemente cette interface et donne ses propres creerXxx().
public interface IEtatPassagerTest {

    IEtatPassager creerAssis();

    IEtatPassager creerDehors();

    IEtatPassager creerDebout();

    void setUp() throws Exception;

    void tearDown() throws Exception;

    void testEtatPassager();

    void testEstExterieur();

    void testEstAssis();

    void testEstDebout();

    void testEstInterieur();
}
