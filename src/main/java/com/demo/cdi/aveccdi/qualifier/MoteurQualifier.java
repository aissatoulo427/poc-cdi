package com.demo.cdi.aveccdi.qualifier;

import jakarta.enterprise.util.Nonbinding;
import jakarta.inject.Qualifier;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Qualificateur permettant de distinguer plusieurs implémentations de Moteur.
 * (Exemple du tutoriel : @MoteurQualifier(marque = "X1"))
 *
 * - "marque" participe à la résolution : X1 != X2
 * - "commentaire" est @Nonbinding : ignoré lors de la résolution
 */
@Qualifier
@Retention(RUNTIME)
@Target({TYPE, METHOD, FIELD, PARAMETER})
public @interface MoteurQualifier {

    String marque();

    @Nonbinding
    String commentaire() default "";
}
