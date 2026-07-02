package com.demo.cdi.aveccdi.event;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

import java.util.logging.Logger;

/**
 * Observateur : totalement decouple de la Voiture.
 * La Voiture "fire" un evenement, ce bean le recoit via @Observes,
 * sans qu'aucun des deux ne connaisse l'autre.
 */
@ApplicationScoped
public class DemarrageObserver {

    @Inject
    private Logger logger; // injecte par LoggerProducer

    public void surDemarrage(@Observes final Demarrage demarrage) {
        logger.info("[EVENEMENT] Un vehicule a demarre avec un moteur "
                + demarrage.getMarqueMoteur());
    }
}
