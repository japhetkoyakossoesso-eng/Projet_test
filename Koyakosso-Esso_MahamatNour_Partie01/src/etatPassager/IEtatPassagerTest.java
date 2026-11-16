package etatPassager;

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
