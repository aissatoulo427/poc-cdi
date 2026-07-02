package com.demo.cdi.aveccdi.moteur;

import com.demo.cdi.aveccdi.qualifier.MoteurQualifier;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.logging.Logger;

@ApplicationScoped
@MoteurQualifier(marque = "X1", commentaire = "le moteur d'origine")
public class MoteurX1 implements Moteur {

    private static final Logger LOGGER = Logger.getLogger(MoteurX1.class.getName());

    @Override
    public String getMarque() {
        return "X1";
    }

    @Override
    public void demarrer() {
        LOGGER.info("Vroum vroum (moteur X1)");
    }
}
