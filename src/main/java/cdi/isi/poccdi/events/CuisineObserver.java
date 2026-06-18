// ======================================================================
// ANNOTATIONS CDI UTILISEES ICI :
//   @ApplicationScoped -> une seule cuisine, partagee
//   @Observes          -> la methode est appelee par CDI quand un
//                         CommandePassee est declenche (reception event).
// ======================================================================
package cdi.isi.poccdi.events;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

/**
 * Bonus : evenements CDI.
 *
 * La cuisine "observe" les commandes. Quand le serveur passe une commande
 * (evenement CommandePassee), la methode annotee @Observes est appelee
 * automatiquement par CDI. Le serveur ne connait pas la cuisine : c'est CDI
 * qui fait le lien (decouplage total emetteur / recepteur).
 */
@ApplicationScoped
public class CuisineObserver {

    private String etat = "(aucune commande recue pour l'instant)";

    public void surCommandePassee(@Observes CommandePassee commande) {
        this.etat = "Cuisine : preparation de '" + commande.getPlat() + "' lancee !";
    }

    public String getEtat() {
        return etat;
    }
}
