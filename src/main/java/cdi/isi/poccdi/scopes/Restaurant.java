// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @ApplicationScoped
//   -> 1 seule instance pour toute l'appli (id IDENTIQUE a chaque appel).
// ======================================================================
package cdi.isi.poccdi.scopes;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.UUID;

/**
 * @ApplicationScoped : il n'y a qu'UN SEUL restaurant pour tous les clients.
 *
 * L'instance est unique et partagee dans toute l'application : son id reste
 * donc IDENTIQUE a chaque appel / rafraichissement.
 */
@ApplicationScoped
public class Restaurant {

    private final String id = UUID.randomUUID().toString().substring(0, 8);

    public String getId() {
        return id;
    }
}
