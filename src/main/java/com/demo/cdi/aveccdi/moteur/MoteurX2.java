package com.demo.cdi.aveccdi.moteur;

import com.demo.cdi.aveccdi.qualifier.MoteurQualifier;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.logging.Logger;

/**
 * Deuxieme implementation : sans le qualificateur, CDI ne saurait pas
 * laquelle injecter (AmbiguousResolutionException).
 * Le qualificateur @MoteurQualifier(marque = "...") leve l'ambiguite.
 */
@ApplicationScoped
@MoteurQualifier(marque = "X2", commentaire = "le nouveau moteur, plus puissant")
public class MoteurX2 implements Moteur {

    private static final Logger LOGGER = Logger.getLogger(MoteurX2.class.getName());

    @Override
    public String getMarque() {
        return "X2";
    }

    @Override
    public void demarrer() {
        LOGGER.info("VROOOUM (moteur X2, plus puissant)");
    }
}
