package com.demo.cdi.sanscdi;

/**
 * AVANT CDI : c'est nous qui faisons le travail du conteneur.
 * Chaque "new" et chaque "set" est du code de plomberie qui disparaitra avec CDI.
 */
public class MainSansCdi {

    public static void main(final String[] args) {
        // 1. instancier les dependances a la main
        final Moteur moteur = new MoteurX1();
        final Couleur couleur = new Couleur("rouge");

        // 2. les brancher a la main
        final Voiture voiture = new Voiture();
        voiture.setMoteur(moteur);
        voiture.setCouleur(couleur);

        // 3. enfin, utiliser l'objet
        voiture.demarrer();
        voiture.accelerer(90f);
        voiture.freiner();
    }
}
