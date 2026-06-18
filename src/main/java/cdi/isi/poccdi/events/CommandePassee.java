// ======================================================================
// AUCUNE annotation CDI ici : simple POJO transporte par l'evenement.
//   L'emission se fait dans EventsResource, la reception via @Observes.
// ======================================================================
package cdi.isi.poccdi.events;

/**
 *  evenements CDI.
 *
 * Payload de l'evenement : "une commande vient d'etre passee", avec le plat
 * demande. C'est un simple POJO.
 */
public class CommandePassee {

    private final String plat;

    public CommandePassee(String plat) {
        this.plat = plat;
    }

    public String getPlat() {
        return plat;
    }
}
