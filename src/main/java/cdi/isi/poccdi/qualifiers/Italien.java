// ======================================================================
// ANNOTATION CDI UTILISEE ICI : @Qualifier
//   -> definit un qualifier personnalise @Italien (etiquette une impl).
// ======================================================================
package cdi.isi.poccdi.qualifiers;

import jakarta.inject.Qualifier;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Qualifier personnalise designant le chef italien.
 */
@Qualifier
@Retention(RUNTIME)
@Target({TYPE, METHOD, FIELD, PARAMETER})
public @interface Italien {
}
