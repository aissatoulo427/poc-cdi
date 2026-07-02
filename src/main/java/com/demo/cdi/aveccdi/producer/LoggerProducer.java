package com.demo.cdi.aveccdi.producer;

import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Produces;
import jakarta.enterprise.inject.spi.InjectionPoint;

import java.util.logging.Logger;

/**
 * Producteur : permet de rendre injectable un objet que CDI ne sait pas
 * creer lui-meme (classe d'une lib externe, objet configurable...).
 * Exemple classique du tutoriel : produire un Logger adapte a la classe
 * dans laquelle il est injecte, grace a InjectionPoint.
 */
@Dependent
public class LoggerProducer {

    @Produces
    public Logger creerLogger(final InjectionPoint injectionPoint) {
        final String classe = injectionPoint.getMember().getDeclaringClass().getName();
        return Logger.getLogger(classe);
    }
}
