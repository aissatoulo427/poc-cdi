# POC CDI — Contexts and Dependency Injection

Démonstration pratique des concepts de **CDI** (Jakarta EE) à travers une métaphore
filée : **le restaurant** 🍽️. Chaque concept est exposé par une URL appelée dans le
navigateur pendant l'exposé.

> L'idée : le **client** ne va pas en cuisine. Il s'installe, le **serveur** lui apporte
> ce qu'il faut, et le **cuisinier** prépare les plats. Personne ne « fabrique » lui-même
> ce dont il a besoin : tout est **fourni**. C'est exactement ce que fait CDI.

Stack : Java 17 · Jakarta EE · **Jersey** (REST/JAX-RS) · **Weld** (implémentation CDI) ·
packaging WAR.

---

## Lancer l'application

1. Ouvrir le projet dans IntelliJ IDEA.
2. Configurer un serveur **Tomcat 10+** (Jakarta EE 9+, paquet `jakarta.*`).
3. Déployer l'artefact `poc-cdi:war exploded` et démarrer.
4. Les endpoints sont sous `http://localhost:8090/poc-cdi/api/...`
   (port 8090, contexte `/poc-cdi`).

> Rien n'est mappé sur la racine `/` : un 404 à la racine est **normal**. Tout est sous `/api`.

---

## Les endpoints (un par concept)

| Concept | URL | Métaphore restaurant |
|---------|-----|----------------------|
| 0. Vocabulaire (intro) | `GET /api/cdi` | Conteneur, bean, producer : les bases avant la démo |
| 1. Injection (`@Inject`) | `GET /api/injection` | Le serveur reçoit son cuisinier, il ne le « fabrique » pas |
| 2. Scopes | `GET /api/scopes` | 1 restaurant, des tables, des commandes, des assiettes |
| 3. Qualifiers | `GET /api/qualifiers` | Choisir le chef italien ou le chef japonais |
| Bonus : Producers | `GET /api/producers` | Fabriquer le menu du jour |
| Bonus : Événements | `GET /api/events` | Le serveur passe la commande, la cuisine réagit |
| (Scaffold initial) | `GET /api/hello-world` | Endpoint d'origine, sans CDI |

### Routes complètes (à copier-coller dans le navigateur)

Port **8090**, contexte **`/poc-cdi`** :

```
http://localhost:8090/poc-cdi/api/cdi
http://localhost:8090/poc-cdi/api/injection
http://localhost:8090/poc-cdi/api/scopes
http://localhost:8090/poc-cdi/api/qualifiers
http://localhost:8090/poc-cdi/api/producers
http://localhost:8090/poc-cdi/api/events
http://localhost:8090/poc-cdi/api/hello-world
```

---

## Concept 1 — Injection de base (`@Inject`)

**Annotation clé** : `@Inject`

Le `Serveur` a besoin d'un `Cuisinier`, mais il n'écrit **jamais** `new Cuisinier()`.
C'est CDI (le « restaurant ») qui lui affecte un cuisinier via `@Inject`. La ressource
appelle le serveur, qui appelle le cuisinier : une chaîne d'injection entièrement gérée
par CDI.

**Message à dire** : *« Le client ne va pas en cuisine : on lui apporte son plat. Pareil
dans le code, je déclare juste `@Inject` et CDI me fournit l'objet — c'est l'inversion
de contrôle. »*

Fichiers : `injection/Cuisinier.java`, `Serveur.java`, `InjectionResource.java`

---

## Concept 2 — Scopes / portées

**Annotations clés** : `@ApplicationScoped`, `@SessionScoped`, `@RequestScoped`, `@Dependent`

Le scope définit le **cycle de vie** d'un bean (combien d'instances, pendant combien de
temps). Chaque bean expose un id créé à sa naissance :

| Classe | Scope | Métaphore | Comportement |
|--------|-------|-----------|--------------|
| `Restaurant` | `@ApplicationScoped` | un seul resto pour tous | id **identique** à chaque appel |
| `Table` | `@SessionScoped` | une table par client | id **stable** dans la même session |
| `Commande` | `@RequestScoped` | un ticket par demande | id **change** à chaque requête |
| `Assiette` | `@Dependent` | une assiette par service | nouvelle par point d'injection |

**Démo** :
- Rafraîchir `/api/scopes` plusieurs fois → la `Commande` change, le `Restaurant` non.
- Rouvrir la page en **navigation privée** → la `Table` change (nouvelle session).

**Message à dire** : *« C'est CDI qui décide combien de temps vit l'objet, pas moi. »*

Fichiers : `scopes/*.java`

---

## Concept 3 — Qualifiers (`@Qualifier`)

**Annotations clés** : `@Qualifier`, et les qualifiers personnalisés `@Italien`, `@Japonais`

Quand une interface a **plusieurs implémentations**, CDI ne peut pas deviner laquelle
injecter (erreur d'ambiguïté). On l'aide avec des **qualifiers** : des annotations qui
étiquettent chaque implémentation.

`Chef` a deux implémentations : `ChefItalien` (`@Italien`) et `ChefJaponais` (`@Japonais`).

```java
@Inject @Italien  Chef chefItalien;
@Inject @Japonais Chef chefJaponais;
```

**Message à dire** : *« Deux chefs, même métier. Sans qualifier, CDI lèverait une
exception d'ambiguïté. Le qualifier dit lequel je veux. »*

Fichiers : `qualifiers/*.java`

---

## Bonus — Producteurs (`@Produces`)

**Annotation clé** : `@Produces` (sur une méthode)

Le `Menu` n'a aucune annotation CDI et un constructeur avec paramètres : CDI ne sait pas
le créer seul. Une méthode `@Produces` le **fabrique** (le « plat du jour »), et CDI peut
alors l'injecter partout.

**Quand l'utiliser** : objets de librairies tierces, valeurs lues d'une config, objets à
construire manuellement…

Fichiers : `producers/*.java`

---

## Bonus — Événements (`@Observes`)

**Annotations clés** : `Event<T>` (émission), `@Observes` (réception)

Le serveur « passe » une commande en déclenchant un `CommandePassee` (`fire`). La
`CuisineObserver` réagit via une méthode `@Observes`. Le serveur ne connaît pas la
cuisine : CDI fait le lien. C'est un **découplage** fort (pattern observateur).

Fichiers : `events/*.java`

---

## Notes techniques (pour répondre aux questions)

- **CDI vs Spring** : CDI est le standard Jakarta EE ; Spring a son propre conteneur
  d'injection. Concepts très proches (injection, beans, scopes).
- **`beans.xml`** : active CDI dans le module. Ici `bean-discovery-mode="all"` pour que
  tous les beans soient découverts.
- **Weld** : l'implémentation de référence de la spécification CDI (comme Tomcat
  implémente la spec Servlet).
- **Proxies** : pour les portées « normales » (Application/Session/Request), CDI injecte
  un proxy qui redirige vers la bonne instance selon le contexte actif. C'est ce qui
  permet d'injecter une `Commande` (@RequestScoped) dans un bean à durée de vie plus
  longue.
- **`@SessionScoped` et `Serializable`** : les portées « passivantes » (Session,
  Conversation) exigent que le bean soit `Serializable`, car le conteneur peut le
  sérialiser/désérialiser (passivation de session).
