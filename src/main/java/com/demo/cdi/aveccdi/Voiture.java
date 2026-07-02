package com.demo.cdi.aveccdi;

import com.demo.cdi.aveccdi.event.Demarrage;
import com.demo.cdi.aveccdi.interceptor.Audited;
import com.demo.cdi.aveccdi.moteur.Moteur;
import com.demo.cdi.aveccdi.qualifier.MoteurQualifier;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;

import java.util.logging.Logger;

/**
 * APRES CDI : plus aucun setter, plus aucun "new".
 * Le conteneur trouve les beans, les instancie, gere leur cycle de vie
 * et les injecte. Comparer avec sanscdi.Voiture !
 */
@ApplicationScoped
@Audited // -> toutes les methodes passent par l'AuditInterceptor
public class Voiture implements Vehicule {

    @Inject
    @MoteurQualifier(marque = "X1") // sans qualificateur : ambiguite X1/X2
    private Moteur moteur;

    @Inject
    private Couleur couleur;

    @Inject
    private Logger logger; // fourni par LoggerProducer (@Produces)

    @Inject
    private Event<Demarrage> demarrageEvent; // bus d'evenements CDI

    private float vitesseActuelle = 0f;

    @Override
    public void demarrer() {
        moteur.demarrer();
        logger.info("La voiture " + couleur.getNom()
                + " (moteur " + moteur.getMarque() + ") demarre.");
        demarrageEvent.fire(new Demarrage(moteur.getMarque()));
    }

    @Override
    public void accelerer(final float vitesse) {
        this.vitesseActuelle = vitesse;
        logger.info("Vitesse : " + vitesseActuelle + " km/h");
    }

    @Override
    public void freiner() {
        this.vitesseActuelle = vitesseActuelle * 0.8f;
        logger.info("Freinage, vitesse : " + vitesseActuelle + " km/h");
    }
}
