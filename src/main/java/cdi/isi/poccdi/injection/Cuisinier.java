// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @ApplicationScoped
//   -> une seule instance de Cuisinier, partagee dans toute l'application.
// ======================================================================
package cdi.isi.poccdi.injection;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Le cuisinier sait preparer un plat.
 *
 * C'est la "dependance" : un objet dont le serveur a besoin pour faire son
 * travail, mais que le serveur ne fabrique pas lui-meme.
 */
@ApplicationScoped
public class Cuisinier {

    public String preparerPlat(String plat) {
        return "Le cuisinier prepare : " + plat + ".";
    }
}
