// ======================================================================
// ANNOTATIONS CDI UTILISEES ICI :
//   @ApplicationScoped -> une seule instance de Serveur
//   @Inject            -> CDI fournit le Cuisinier (jamais 'new')
// ======================================================================
package cdi.isi.poccdi.injection;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Metaphore du restaurant : le serveur ne cuisine pas lui-meme.
 *
 * Il a besoin d'un cuisinier, mais il ne va PAS le fabriquer (pas de
 * "new Cuisinier()"). C'est le restaurant - ici CDI - qui lui affecte un
 * cuisinier via @Inject.
 */
@ApplicationScoped
public class Serveur {

    @Inject
    private Cuisinier cuisinier; // fourni par CDI, jamais "new"

    public String servir(String plat) {
        return "Le serveur prend la commande, puis l'apporte. "
                + cuisinier.preparerPlat(plat);
    }
}
