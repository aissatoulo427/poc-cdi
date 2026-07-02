package com.demo.cdi.sanscdi;

/**
 * AVANT CDI : la voiture reçoit ses dépendances par des setters.
 * C'est le code appelant (le main) qui doit tout instancier et tout brancher.
 *
 * Problèmes à souligner pendant la démo :
 *  - la classe appelante doit connaître les implémentations concrètes (new MoteurX1())
 *  - le câblage est répété partout où on a besoin d'une Voiture
 *  - difficile de changer d'implémentation, de gérer le cycle de vie, de tester
 */
public class Voiture {

    private Moteur moteur;
    private Couleur couleur;
    private float vitesseActuelle = 0f;

    // Dans le tutoriel : "public setMoteur(...)" -> il manquait le type de retour void
    public void setMoteur(final Moteur moteur) {
        this.moteur = moteur;
    }

    public void setCouleur(final Couleur couleur) {
        this.couleur = couleur;
    }

    public void demarrer() {
        moteur.demarrer();
        System.out.println("[SANS CDI] La voiture " + couleur.getNom()
                + " (moteur " + moteur.getMarque() + ") demarre.");
    }

    public void accelerer(final float vitesse) {
        this.vitesseActuelle = vitesse;
        System.out.println("[SANS CDI] Vitesse : " + vitesseActuelle + " km/h");
    }

    // Dans le tutoriel : "freiner = vitesse * 0.8;" -> corrigé
    public void freiner() {
        this.vitesseActuelle = vitesseActuelle * 0.8f;
        System.out.println("[SANS CDI] Freinage, vitesse : " + vitesseActuelle + " km/h");
    }
}
