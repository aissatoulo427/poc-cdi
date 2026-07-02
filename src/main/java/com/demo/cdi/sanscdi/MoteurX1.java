package com.demo.cdi.sanscdi;

// NB : dans le tutoriel il y avait "pubic class" -> corrigé en "public class"
public class MoteurX1 implements Moteur {

    @Override
    public String getMarque() {
        return "X1";
    }

    @Override
    public void demarrer() {
        System.out.println("[SANS CDI] Vroum vroum (moteur X1)");
    }
}
