package cdi.isi.poccdi;

import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

/**
 * Endpoint : GET /api/cdi
 *
 * Page d'introduction de l'expose : explique le vocabulaire de base de CDI
 * (conteneur, bean, producer) avant de montrer les concepts un par un.
 */
@Path("/cdi")
@RequestScoped
public class VocabulaireResource {

    @GET
    @Produces("text/plain")
    public String vocabulaire() {
        return "=== CDI : le vocabulaire de base ===\n\n"
                + "CDI = Contexts and Dependency Injection.\n"
                + "C'est le standard de Jakarta EE pour CREER et FOURNIR automatiquement\n"
                + "les objets dont une application a besoin.\n\n"

                + "------------------------------------------------------------\n"
                + "1) LE CONTENEUR CDI\n"
                + "------------------------------------------------------------\n"
                + "  DEFINITION : c'est le 'chef d'orchestre'. Au demarrage de l'appli, il\n"
                + "    scanne les classes, cree les objets (beans) et les fournit a ceux qui\n"
                + "    les demandent. Ici, le conteneur est Weld (l'implementation de CDI).\n"
                + "  IMAGE : c'est le RESTAURANT lui-meme, l'organisation qui embauche le\n"
                + "    personnel et l'affecte la ou il faut.\n"
                + "  A DIRE : \"Le conteneur gere le cycle de vie des objets a ma place.\"\n\n"

                + "------------------------------------------------------------\n"
                + "2) UN BEAN\n"
                + "------------------------------------------------------------\n"
                + "  DEFINITION : un bean est simplement un OBJET que le conteneur CDI cree\n"
                + "    et gere pour toi (au lieu que tu fasses 'new'). Une classe devient un\n"
                + "    bean quand CDI peut la decouvrir (ex : via une annotation de scope).\n"
                + "  IMAGE : un MEMBRE du personnel du restaurant (serveur, cuisinier...) :\n"
                + "    le restaurant le cree et decide combien de temps il reste.\n"
                + "  EXEMPLE :\n"
                + "    @ApplicationScoped\n"
                + "    public class Cuisinier { ... }   // <- ceci est un bean CDI\n"
                + "  A DIRE : \"Un bean, c'est un objet gere par CDI, pas par moi.\"\n\n"

                + "------------------------------------------------------------\n"
                + "3) UN PRODUCER (@Produces)\n"
                + "------------------------------------------------------------\n"
                + "  DEFINITION : parfois CDI ne sait pas creer un objet tout seul\n"
                + "    (constructeur avec parametres, objet d'une librairie, valeur de config).\n"
                + "    Un producer est une METHODE annotee @Produces qui fabrique cet objet.\n"
                + "    CDI appelle cette methode quand quelqu'un demande l'objet via @Inject.\n"
                + "  IMAGE : une RECETTE. Le plat (l'objet) n'existe pas tout fait : la\n"
                + "    recette explique comment le composer, puis on peut le servir partout.\n"
                + "  EXEMPLE :\n"
                + "    @Produces @ApplicationScoped\n"
                + "    public Menu produireMenuDuJour() { return new Menu(\"Risotto\", 14.50); }\n"
                + "  A DIRE : \"Un producer, c'est moi qui fabrique le bean ; CDI l'injecte ensuite.\"\n\n"

                + "------------------------------------------------------------\n"
                + "EN RESUME\n"
                + "------------------------------------------------------------\n"
                + "  Le CONTENEUR cree les BEANS et les injecte (@Inject) la ou on les demande.\n"
                + "  Quand il ne peut pas creer un objet seul, on lui donne un PRODUCER (@Produces).\n\n"

                + "------------------------------------------------------------\n"
                + "LA SUITE DE LA DEMO (chaque concept a sa page)\n"
                + "------------------------------------------------------------\n"
                + "  /api/injection   -> @Inject     (injection de base)\n"
                + "  /api/scopes      -> les portees  (cycle de vie des beans)\n"
                + "  /api/qualifiers  -> @Qualifier   (choisir parmi plusieurs implementations)\n"
                + "  /api/producers   -> @Produces    (fabriquer un bean)\n"
                + "  /api/events      -> @Observes    (evenements, decouplage)";
    }
}
