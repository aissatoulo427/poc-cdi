# Démo CDI — Avant / Après

Projet de démonstration basé sur le tutoriel « Introduction à CDI » de Romain Manni-Bucau
(https://rmannibucau.developpez.com/tutoriels/cdi/introduction-cdi/), adapté à Jakarta CDI 4
(Weld 5, Java 17+) et corrigé des coquilles de l'article.

## Prérequis

- Java 17 ou plus
- Maven 3.8+

## Lancer la démo

**1. AVANT CDI** (câblage manuel, aucune dépendance) :

```bash
mvn compile exec:java -Dexec.mainClass=com.demo.cdi.sanscdi.MainSansCdi
```

**2. APRÈS CDI** (le conteneur Weld fait tout) :

```bash
mvn compile exec:java -Dexec.mainClass=com.demo.cdi.aveccdi.MainAvecCdi
```

(ou simplement `mvn compile exec:java`, la classe par défaut est MainAvecCdi)

## Déroulé conseillé pour la présentation

1. **Ouvrir `sanscdi/MainSansCdi.java`** : montrer les `new`, les `setXxx()`.
   Problèmes : couplage aux implémentations concrètes, plomberie répétée,
   cycle de vie non géré, tests difficiles.

2. **Ouvrir `aveccdi/Voiture.java`** : les setters ont disparu, remplacés
   par `@Inject`. Montrer `MainAvecCdi.java` : on démarre le conteneur
   (`SeContainerInitializer`) et on demande le bean, c'est tout.

3. **Qualificateurs** (`qualifier/MoteurQualifier.java`) : deux moteurs
   X1 et X2 implémentent la même interface. Démo choc : retirer le
   `@MoteurQualifier(marque = "X1")` sur le champ dans Voiture et relancer
   → `AmbiguousResolutionException`. Le remettre → ça marche.

4. **Scopes** : `@ApplicationScoped` sur les beans = une seule instance
   partagée. Mentionner @RequestScoped, @SessionScoped, @Dependent.

5. **Producteur** (`producer/LoggerProducer.java`) : rendre injectable un
   objet que CDI ne sait pas créer. Ici un Logger paramétré via
   `InjectionPoint` avec la classe qui le reçoit.

6. **Intercepteur** (`interceptor/`) : `@Audited` sur Voiture → chaque appel
   est logué avec sa durée. Logique TECHNIQUE transverse. Activé dans
   `beans.xml`.

7. **Décorateur** (`decorator/PasTropViteDecorator.java`) : logique MÉTIER
   autour de l'interface Vehicule → la vitesse est bridée à 50 km/h
   (on demande 90, on obtient 50). Activé dans `beans.xml`.

8. **Événements** (`event/`) : `voiture.demarrer()` fait un
   `demarrageEvent.fire(...)`, l'observateur `@Observes` réagit sans
   qu'aucune des deux classes ne connaisse l'autre.

## Corrections par rapport au code du tutoriel

- `pubic class` → `public class`
- `public setMoteur(...)` → `public void setMoteur(...)`
- `freiner = vitesse * 0.8;` → `vitesseActuelle = vitesseActuelle * 0.8f;`
- `Math.max(50, vitesse)` → `Math.min(50, vitesse)` (pour brider à 50)
- `@Rentention` → `@Retention`
- beans.xml : balise fermante `</class>` (au lieu de `<class>`)
- Migration `javax.*` → `jakarta.*` (CDI 4 / Weld 5), et mode standalone
  standardisé `SeContainer` (CDI 2+) au lieu du bootstrap propriétaire.
