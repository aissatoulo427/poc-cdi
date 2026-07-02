package com.demo.cdi.aveccdi;

/**
 * Interface du vehicule : necessaire pour pouvoir poser un decorateur
 * (un decorateur CDI decore une interface via @Delegate).
 */
public interface Vehicule {

    void demarrer();

    void accelerer(float vitesse);

    void freiner();
}
