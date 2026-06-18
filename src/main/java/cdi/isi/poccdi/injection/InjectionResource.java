// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @Inject
//   -> CDI fournit le Serveur (point d'entree de la chaine d'injection).
//   (@Path, @GET, @Produces sont des annotations JAX-RS, pas CDI.)
// ======================================================================
package cdi.isi.poccdi.injection;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

/**
 * Endpoint : GET /api/injection
 *
 * Demontre l'injection de dependance. Le "client" (cette ressource) ne va
 * jamais en cuisine : il demande au serveur, qui a lui-meme recu son cuisinier
 * via @Inject. Aucun "new" n'est ecrit dans tout l'enchainement.
 */
@Path("/injection")
@RequestScoped
public class InjectionResource {

    @Inject
    private Serveur serveur;

    @GET
    @Produces("text/plain")
    public String injection() {
        return "=== Concept 1 : Injection de base (@Inject) ===\n\n"
                + "DEFINITION\n"
                + "  L'injection de dependance : un objet (le Serveur) a besoin d'un autre\n"
                + "  objet (le Cuisinier) pour travailler. Au lieu de le creer lui-meme avec\n"
                + "  'new', il le DECLARE avec @Inject, et c'est CDI qui le lui fournit.\n\n"
                + "IMAGE MENTALE\n"
                + "  Le serveur ne fabrique pas son cuisinier : le restaurant l'embauche et\n"
                + "  le lui affecte. Le serveur se contente de l'utiliser.\n\n"
                + "LE BEAN ICI\n"
                + "  Cuisinier = la dependance (le service qui fait le travail).\n"
                + "  Serveur   = la classe qui a besoin du Cuisinier et le recoit par @Inject.\n"
                + "  (un 'bean' = un objet que CDI cree et gere pour toi.)\n\n"
                + "POURQUOI C'EST UTILE\n"
                + "  - Couplage faible : le Serveur depend du TYPE Cuisinier, pas d'une\n"
                + "    instance precise -> on peut changer d'implementation sans toucher au Serveur.\n"
                + "  - Testable : on peut injecter un faux Cuisinier (mock) pour les tests.\n"
                + "  - Separation des roles : creer/gerer les objets = le travail de CDI.\n\n"
                + "SANS CDI (le code qu'on ecrirait, et ses defauts)\n"
                + "  private Cuisinier cuisinier = new Cuisinier();\n"
                + "  -> couplage fort : le Serveur est colle a CETTE classe, difficile a tester\n"
                + "     et a faire evoluer.\n\n"
                + "EXEMPLE (dans le code, avec CDI)\n"
                + "  @Inject\n"
                + "  private Cuisinier cuisinier;   // fourni par CDI, jamais 'new'\n\n"
                + "COMMENT CDI S'Y PREND\n"
                + "  Au demarrage, CDI scanne les classes, repere une implementation compatible\n"
                + "  avec le type demande, l'instancie (selon son scope) et la place dans le\n"
                + "  champ annote @Inject. Tout est automatique.\n\n"
                + "RESULTAT\n"
                + "  " + serveur.servir("une pizza margherita") + "\n"
                + "  (chaine : Ressource -> Serveur -> Cuisinier, tout injecte)\n\n"
                + "A DIRE\n"
                + "  \"Je ne cree pas mes dependances, je les demande avec @Inject.\n"
                + "   C'est l'inversion de controle : c'est le conteneur qui controle la creation.\"";
    }
}
