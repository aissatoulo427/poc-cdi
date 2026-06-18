// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @Inject
//   -> injecte le Menu fabrique par la methode @Produces (MenuProducer).
// ======================================================================
package cdi.isi.poccdi.producers;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

/**
 * Endpoint : GET /api/producers
 *
 * Demontre @Produces : on injecte un Menu qui a ete FABRIQUE par une methode
 * productrice, et non decouvert directement par CDI.
 */
@Path("/producers")
@RequestScoped
public class ProducersResource {

    @Inject
    private Menu menu;

    @GET
    @Produces("text/plain")
    public String producers() {
        return "=== Bonus : Producteurs (@Produces) ===\n\n"
                + "DEFINITION\n"
                + "  Une methode qui fabrique un objet que CDI ne sait pas creer seul\n"
                + "  (constructeur avec parametres, valeurs de config, librairie tierce...).\n\n"
                + "IMAGE MENTALE\n"
                + "  Le menu du jour n'est pas tout fait : une methode le compose, puis on\n"
                + "  peut le servir partout.\n\n"
                + "LE BEAN ICI\n"
                + "  Menu          = l'objet produit (le menu du jour), injectable partout\n"
                + "  MenuProducer  = la 'recette' : la methode @Produces qui fabrique le Menu\n\n"
                + "LE PROBLEME (pourquoi @Inject ne suffit pas)\n"
                + "  Menu n'a pas d'annotation CDI et son constructeur prend des parametres :\n"
                + "  Menu(String platDuJour, double prix). CDI ne sait pas quoi passer ->\n"
                + "  il ne peut pas le creer tout seul.\n\n"
                + "LA SOLUTION (@Produces)\n"
                + "  On ecrit une methode qui construit le Menu a notre facon. CDI appelle\n"
                + "  cette methode quand quelqu'un demande un Menu via @Inject.\n\n"
                + "EXEMPLE (dans le code)\n"
                + "  @Produces @ApplicationScoped\n"
                + "  public Menu produireMenuDuJour() { return new Menu(\"Risotto\", 14.50); }\n\n"
                + "QUAND L'UTILISER\n"
                + "  - objets d'une librairie tierce (qu'on ne peut pas annoter)\n"
                + "  - valeurs lues d'un fichier de config / base de donnees\n"
                + "  - choisir l'objet a creer selon une condition\n\n"
                + "RESULTAT (Menu injecte ici via @Inject)\n"
                + "  Plat du jour : " + menu.getPlatDuJour() + "\n"
                + "  Prix         : " + menu.getPrix() + " EUR\n\n"
                + "A DIRE\n"
                + "  \"@Produces, c'est MOI qui fabrique le bean, et CDI s'occupe ensuite de\n"
                + "   l'injecter. Utile quand CDI ne peut pas le creer seul.\"";
    }
}
