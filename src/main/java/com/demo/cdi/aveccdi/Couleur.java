package com.demo.cdi.aveccdi;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Simple bean CDI : aucune configuration necessaire,
 * la presence de beans.xml (ou d'une annotation de scope) suffit
 * pour que le conteneur sache le creer et l'injecter.
 */
@ApplicationScoped
public class Couleur {

    public String getNom() {
        return "rouge";
    }
}
