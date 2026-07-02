package com.demo.cdi.aveccdi.event;

/**
 * Simple objet transporte par le bus d'evenements CDI.
 */
public class Demarrage {

    private final String marqueMoteur;

    public Demarrage(final String marqueMoteur) {
        this.marqueMoteur = marqueMoteur;
    }

    public String getMarqueMoteur() {
        return marqueMoteur;
    }
}
