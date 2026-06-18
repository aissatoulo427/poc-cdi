// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @Dependent
//   -> portee par defaut : 1 nouvelle instance par point d'injection.
// ======================================================================
package cdi.isi.poccdi.scopes;

import jakarta.enterprise.context.Dependent;

import java.util.UUID;

/**
 * @Dependent : une nouvelle assiette pour CHAQUE point d'injection.
 *
 * C'est la portee par defaut. L'assiette "appartient" a celui qui l'injecte :
 * elle n'est jamais partagee.
 */
@Dependent
public class Assiette {

    private final String id = UUID.randomUUID().toString().substring(0, 8);

    public String getId() {
        return id;
    }
}
