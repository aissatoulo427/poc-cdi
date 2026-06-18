// ======================================================================
// ANNOTATIONS CDI UTILISEES ICI :
//   @Japonais          -> qualifier qui identifie cette implementation
//   @ApplicationScoped -> une seule instance partagee
// ======================================================================
package cdi.isi.poccdi.qualifiers;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation "japonaise" du Chef, identifiee par le qualifier @Japonais.
 */
@Japonais
@ApplicationScoped
public class ChefJaponais implements Chef {

    @Override
    public String preparerSpecialite() {
        return "Le chef japonais prepare des sushis.";
    }
}
