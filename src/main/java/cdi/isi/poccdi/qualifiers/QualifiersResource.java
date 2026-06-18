// ======================================================================
// ANNOTATIONS CDI UTILISEES ICI : @Inject combine a un qualifier
//   @Inject @Italien  Chef  -> choisit l'implementation ChefItalien
//   @Inject @Japonais Chef  -> choisit l'implementation ChefJaponais
// ======================================================================
package cdi.isi.poccdi.qualifiers;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

/**
 * Endpoint : GET /api/qualifiers
 *
 * Demontre les qualifiers. Deux chefs implementent la meme interface Chef ;
 * chacun est selectionne par son qualifier (@Italien / @Japonais).
 */
@Path("/qualifiers")
@RequestScoped
public class QualifiersResource {

    @Inject
    @Italien
    private Chef chefItalien;

    @Inject
    @Japonais
    private Chef chefJaponais;

    @GET
    @Produces("text/plain")
    public String qualifiers() {
        return "=== Concept 3 : Qualifiers (@Qualifier) ===\n\n"
                + "DEFINITION\n"
                + "  Un qualifier est une annotation personnalisee qui ETIQUETTE une\n"
                + "  implementation. Quand une interface a plusieurs implementations, le\n"
                + "  qualifier dit a CDI laquelle injecter precisement.\n\n"
                + "IMAGE MENTALE\n"
                + "  Deux chefs (italien, japonais), meme metier 'Chef'. Si tu dis juste\n"
                + "  'envoie-moi un chef', on ne sait pas lequel. Tu precises : @Italien.\n\n"
                + "LE PROBLEME SANS QUALIFIER\n"
                + "  @Inject Chef chef;   // 2 implementations possibles -> CDI ne sait pas !\n"
                + "  Au demarrage, CDI leve une erreur : AmbiguousResolutionException.\n\n"
                + "LES BEANS ICI\n"
                + "  Chef                       = le service (l'interface commune)\n"
                + "  ChefItalien / ChefJaponais = deux implementations du meme service,\n"
                + "                               etiquetees par @Italien / @Japonais\n\n"
                + "EXEMPLE (dans le code)\n"
                + "  @Inject @Italien  Chef chefItalien;   // -> ChefItalien\n"
                + "  @Inject @Japonais Chef chefJaponais;  // -> ChefJaponais\n\n"
                + "COMMENT CA MARCHE\n"
                + "  1) On cree l'annotation @Italien marquee @Qualifier.\n"
                + "  2) On la pose sur l'implementation ChefItalien.\n"
                + "  3) On la repete au point d'injection. CDI fait correspondre les deux.\n\n"
                + "POURQUOI C'EST UTILE\n"
                + "  Choisir une implementation parmi plusieurs sans changer le code client\n"
                + "  (paiement CB/Paypal, notif email/sms, base SQL/NoSQL...).\n\n"
                + "RESULTAT\n"
                + "  " + chefItalien.preparerSpecialite() + "\n"
                + "  " + chefJaponais.preparerSpecialite() + "\n\n"
                + "A DIRE\n"
                + "  \"Sans qualifier, CDI leverait une erreur d'ambiguite.\n"
                + "   @Italien et @Japonais levent le doute.\"";
    }
}
