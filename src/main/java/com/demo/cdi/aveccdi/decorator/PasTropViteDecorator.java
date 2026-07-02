package com.demo.cdi.aveccdi.decorator;

import com.demo.cdi.aveccdi.Vehicule;
import jakarta.annotation.Priority;
import jakarta.decorator.Decorator;
import jakarta.decorator.Delegate;
import jakarta.inject.Inject;
import jakarta.interceptor.Interceptor;

import java.util.logging.Logger;

/**
 * Decorateur : contrairement a l'intercepteur (logique technique transverse),
 * le decorateur ajoute de la logique METIER autour d'une interface.
 * Ici : on bride la vitesse a 50 km/h.
 * Doit etre active dans beans.xml (section <decorators>).
 */
@Decorator
@Priority(Interceptor.Priority.APPLICATION)
public abstract class PasTropViteDecorator implements Vehicule {

    private static final Logger LOGGER = Logger.getLogger(PasTropViteDecorator.class.getName());

    @Inject
    @Delegate
    private Vehicule vehicule; // le "vrai" vehicule decore

    @Override
    public void accelerer(final float vitesse) {
        // Dans le tutoriel : Math.max(50, vitesse) -> corrige en Math.min
        // (pour BRIDER a 50, on prend le minimum entre 50 et la vitesse demandee)
        final float vitesseBridee = Math.min(50f, vitesse);
        if (vitesseBridee < vitesse) {
            LOGGER.info("[DECORATEUR] Pas trop vite ! " + vitesse + " -> " + vitesseBridee + " km/h");
        }
        vehicule.accelerer(vitesseBridee);
    }
}
