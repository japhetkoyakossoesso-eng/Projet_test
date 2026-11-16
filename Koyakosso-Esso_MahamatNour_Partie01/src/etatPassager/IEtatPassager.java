package etatPassager;

// Ce que tous nos etats de passager doivent savoir faire
public interface IEtatPassager {

    // Le passager est-il a l'exterieur du transport ?
    boolean estExterieur();

    // Le passager est-il assis a l'interieur du transport ?
    boolean estAssis();

    // Le passager est-il debout a l'interieur du transport ?
    boolean estDebout();

    // Le passager est-il a l'interieur du transport (assis ou debout) ?
    boolean estInterieur();
}
