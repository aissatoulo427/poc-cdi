// ======================================================================
// ANNOTATIONS CDI UTILISEES ICI :
//   @Italien           -> qualifier qui identifie cette implementation
//   @ApplicationScoped -> une seule instance partagee
// ======================================================================
package cdi.isi.poccdi.qualifiers;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation "italienne" du Chef, identifiee par le qualifier @Italien.
 */
@Italien
@ApplicationScoped
public class ChefItalien implements Chef {

    @Override
    public String preparerSpecialite() {
        return "Le chef italien prepare des pates a la carbonara.";
    }
}
