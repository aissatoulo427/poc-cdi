// ======================================================================
// AUCUNE annotation CDI ici : c'est justement le but.
//   Menu ne peut pas etre cree par CDI seul -> il est fabrique par la
//   methode @Produces de MenuProducer.
// ======================================================================
package cdi.isi.poccdi.producers;

/**
 * @Produces.
 *
 * Le menu du jour. Cet objet n'a aucune annotation CDI et possede un
 * constructeur avec parametres : CDI ne sait donc pas le creer tout seul.
 * C'est une methode @Produces qui va le fabriquer.
 */
public class Menu {

    private final String platDuJour;
    private final double prix;

    public Menu(String platDuJour, double prix) {
        this.platDuJour = platDuJour;
        this.prix = prix;
    }

    public String getPlatDuJour() {
        return platDuJour;
    }

    public double getPrix() {
        return prix;
    }
}
