// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @RequestScoped
//   -> 1 nouvelle instance par requete HTTP (id CHANGE a chaque appel).
// ======================================================================
package cdi.isi.poccdi.scopes;

import jakarta.enterprise.context.RequestScoped;

import java.util.UUID;

/**
 * @RequestScoped : une nouvelle commande (ticket) a CHAQUE requete HTTP.
 *
 * Comme un ticket de caisse : un par demande. Son id change donc a chaque
 * appel / rafraichissement de la page.
 */
@RequestScoped
public class Commande {

    private final String id = UUID.randomUUID().toString().substring(0, 8);

    public String getId() {
        return id;
    }
}
