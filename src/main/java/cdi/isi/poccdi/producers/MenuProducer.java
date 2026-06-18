// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @Produces
//   -> la methode @Produces fabrique le bean Menu (que CDI ne peut pas
//      instancier seul) ; il devient ensuite injectable via @Inject.
// ======================================================================
package cdi.isi.poccdi.producers;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

/**
 * Bonus : @Produces.
 *
 * La methode @Produces fabrique elle-meme le Menu du jour. Utile quand l'objet
 * ne peut pas etre instancie directement par CDI : constructeur avec
 * parametres, valeurs lues depuis une base / un fichier, librairie tierce...
 *
 * Une fois produit, le Menu peut etre injecte avec @Inject partout dans l'appli.
 */
@ApplicationScoped
public class MenuProducer {

    @Produces
    @ApplicationScoped
    public Menu produireMenuDuJour() {
        // En vrai, ces valeurs viendraient d'une base de donnees ou d'un fichier.
        return new Menu("Risotto aux champignons", 14.50);
    }
}
