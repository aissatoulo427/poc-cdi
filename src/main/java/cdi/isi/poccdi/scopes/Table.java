// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @SessionScoped
//   -> 1 instance par session/navigateur (id stable pendant la session).
//   -> portee passivante : le bean DOIT etre Serializable.
// ======================================================================
package cdi.isi.poccdi.scopes;

import jakarta.enterprise.context.SessionScoped;

import java.io.Serializable;
import java.util.UUID;

/**
 * @SessionScoped : une table par client (= une instance par session HTTP).
 *
 * Tant que le client reste (meme navigateur / meme session), c'est la MEME
 * table : l'id reste stable. Un autre client (autre navigateur ou navigation
 * privee) obtient une autre table, donc un autre id.
 *
 * @SessionScoped est une portee "passivante" : le bean doit etre Serializable.
 */
@SessionScoped
public class Table implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String id = UUID.randomUUID().toString().substring(0, 8);

    public String getId() {
        return id;
    }
}
