package com.demo.cdi.aveccdi;

import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;

/**
 * APRES CDI : on demarre le conteneur (ici Weld en mode Java SE),
 * on lui demande le bean Vehicule, et c'est tout.
 * Aucun new, aucun setter : le conteneur a fait tout le cablage,
 * pose l'intercepteur d'audit, le decorateur de vitesse,
 * et branche l'observateur d'evenements.
 */
public class MainAvecCdi {

    public static void main(final String[] args) {
        try (SeContainer container = SeContainerInitializer.newInstance().initialize()) {
            final Vehicule voiture = container.select(Vehicule.class).get();

            voiture.demarrer();      // -> moteur X1 + evenement Demarrage observe
            voiture.accelerer(90f);  // -> le decorateur bride a 50 km/h
            voiture.freiner();
        }
    }
}
