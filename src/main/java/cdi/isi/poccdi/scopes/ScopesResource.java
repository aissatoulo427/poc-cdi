// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @Inject
//   -> injecte les 4 beans de scopes differents pour comparer leurs ids.
// ======================================================================
package cdi.isi.poccdi.scopes;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

/**
 * Endpoint : GET /api/scopes
 *
 * Demontre les portees (scopes) avec la metaphore du restaurant. Rafraichis
 * la page plusieurs fois :
 *  - Restaurant (@ApplicationScoped) : id IDENTIQUE (un seul resto)
 *  - Table (@SessionScoped)          : id stable dans la meme session
 *  - Commande (@RequestScoped)       : id qui CHANGE a chaque requete
 *  - Assiette (@Dependent)           : nouvelle a chaque point d'injection
 */
@Path("/scopes")
@RequestScoped
public class ScopesResource {

    @Inject
    private Restaurant restaurant;

    @Inject
    private Table table;

    @Inject
    private Commande commande;

    @Inject
    private Assiette assiette;

    @GET
    @Produces("text/plain")
    public String scopes() {
        return "=== Concept 2 : Scopes (portees) ===\n\n"
                + "DEFINITION\n"
                + "  Le scope (la portee) decide COMBIEN d'instances d'un bean existent et\n"
                + "  PENDANT COMBIEN DE TEMPS. C'est CDI qui gere ce cycle de vie, pas toi.\n\n"
                + "IMAGE MENTALE (restaurant)\n"
                + "  @ApplicationScoped = le restaurant (un seul pour tous)\n"
                + "  @SessionScoped     = la table (une par client)\n"
                + "  @RequestScoped     = la commande (un ticket par requete)\n"
                + "  @Dependent         = l'assiette (une par service)\n\n"
                + "LE DETAIL DE CHAQUE PORTEE\n"
                + "  @ApplicationScoped : 1 instance pour TOUTE l'appli, tant qu'elle tourne.\n"
                + "      Usage : caches, services sans etat, donnees partagees.\n"
                + "  @SessionScoped : 1 instance par utilisateur connecte (par session HTTP).\n"
                + "      Usage : panier, utilisateur connecte. DOIT etre Serializable.\n"
                + "  @RequestScoped : 1 instance creee au debut d'une requete, detruite a la fin.\n"
                + "      Usage : donnees d'UNE requete (formulaire, audit). Rien n'est partage.\n"
                + "  @Dependent (defaut) : 1 instance par point d'injection ; vit et meurt\n"
                + "      avec l'objet qui l'a injectee.\n\n"
                + "LES BEANS ICI\n"
                + "  Restaurant = l'application entiere (partagee par tous)\n"
                + "  Table      = la session d'un client (un navigateur)\n"
                + "  Commande   = une requete HTTP (un ticket)\n"
                + "  Assiette   = un objet jetable, propre a chaque usage\n\n"
                + "POURQUOI C'EST UTILE\n"
                + "  Choisir le bon scope = controler ce qui est PARTAGE ou ISOLE.\n"
                + "  Exemple : un panier en @ApplicationScoped serait partage par TOUS les\n"
                + "  clients (bug !) ; en @SessionScoped, chacun a le sien.\n\n"
                + "ASTUCE TECHNIQUE (proxy)\n"
                + "  CDI n'injecte pas l'objet directement mais un PROXY : un intermediaire\n"
                + "  qui, a chaque appel, redirige vers la bonne instance selon le contexte\n"
                + "  actif. C'est ce qui permet d'injecter une Commande (@RequestScoped) dans\n"
                + "  un bean a vie plus longue.\n\n"
                + "RESULTAT (id genere a la creation de chaque bean)\n"
                + "  Restaurant @ApplicationScoped : " + restaurant.getId()
                + "   -> IDENTIQUE a chaque appel\n"
                + "  Table      @SessionScoped     : " + table.getId()
                + "   -> stable dans la meme session\n"
                + "  Commande   @RequestScoped     : " + commande.getId()
                + "   -> CHANGE a chaque requete\n"
                + "  Assiette   @Dependent         : " + assiette.getId()
                + "   -> nouvelle par injection\n\n"
                + "A DIRE\n"
                + "  \"RequestScoped = jetable apres chaque requete. SessionScoped = conserve\n"
                + "   pour un client. ApplicationScoped = unique pour tout le monde.\"\n\n"
                + "ASTUCE DEMO\n"
                + "  - rafraichis plusieurs fois : la Commande change, le Restaurant non.\n"
                + "  - ouvre la page en navigation privee : la Table change (autre session).";
    }
}
