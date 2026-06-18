// ======================================================================
// ANNOTATIONS CDI UTILISEES ICI :
//   @Inject Event<CommandePassee> -> objet pour DECLENCHER l'evenement
//   .fire(...)                    -> emission de l'evenement
//   (la reception se fait avec @Observes dans CuisineObserver)
// ======================================================================
package cdi.isi.poccdi.events;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

/**
 * Endpoint : GET /api/events
 *
 * Demontre les evenements CDI : le serveur "passe" une commande (fire) ; CDI
 * appelle automatiquement la cuisine (@Observes) sans que le serveur la
 * connaisse. On verifie ensuite que la cuisine a bien recu la commande.
 */
@Path("/events")
@RequestScoped
public class EventsResource {

    @Inject
    private Event<CommandePassee> commandeEvent;

    @Inject
    private CuisineObserver cuisine;

    @GET
    @Produces("text/plain")
    public String events() {
        // Le serveur declenche l'evenement sans connaitre la cuisine.
        commandeEvent.fire(new CommandePassee("un burger maison"));

        return "=== Bonus : Evenements (@Observes) ===\n\n"
                + "DEFINITION\n"
                + "  Un emetteur declenche un evenement (fire), un observateur y reagit\n"
                + "  (@Observes). Ils ne se connaissent pas : CDI fait le lien.\n\n"
                + "IMAGE MENTALE\n"
                + "  Le serveur crie 'commande passee !'. La cuisine l'entend et cuisine.\n"
                + "  Le serveur ne connait pas la cuisine.\n\n"
                + "LES BEANS ICI\n"
                + "  CommandePassee  = le message transporte (l'evenement)\n"
                + "  EventsResource  = l'emetteur (le serveur) qui declenche avec fire()\n"
                + "  CuisineObserver = l'observateur (la cuisine) qui reagit via @Observes\n\n"
                + "LES 2 COTES (a bien distinguer)\n"
                + "  COTE EMETTEUR  : @Inject Event<CommandePassee> ; puis .fire(...).\n"
                + "                   Il dit 'ca s'est passe' sans savoir qui ecoute.\n"
                + "  COTE OBSERVER  : une methode avec un parametre @Observes CommandePassee.\n"
                + "                   CDI l'appelle automatiquement a chaque fire().\n\n"
                + "EXEMPLE (dans le code)\n"
                + "  commandeEvent.fire(new CommandePassee(\"un burger\"));        // emission\n"
                + "  void surCommandePassee(@Observes CommandePassee c) { ... }   // reception\n\n"
                + "POURQUOI C'EST UTILE\n"
                + "  - Decouplage : l'emetteur ne depend pas des observateurs.\n"
                + "  - Extensible : on peut ajouter d'autres observateurs (mail, stock, log)\n"
                + "    sans toucher a l'emetteur. Un meme evenement peut avoir N observateurs.\n\n"
                + "RESULTAT\n"
                + "  Le serveur passe la commande (evenement declenche).\n"
                + "  Etat cote cuisine : " + cuisine.getEtat() + "\n\n"
                + "A DIRE\n"
                + "  \"fire() = j'emets, @Observes = j'ecoute. Deux classes reliees par CDI :\n"
                + "   c'est le decouplage.\"";
    }
}
