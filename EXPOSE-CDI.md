# Support d'exposé CDI - schémas à dessiner au tableau

Schémas simples (recopiables à la main) alignés sur le POC **restaurant**.
Chaque schéma a sa phrase à dire à l'oral.

---

## 1. Le schéma global CDI (le cœur de l'exposé)

> Idée : **le conteneur CDI fabrique les objets et les fournit (@Inject) à ceux qui les demandent.**

```
                 +-------------------------------+
                 |        CONTENEUR CDI          |
                 |   (Weld - gere les beans)     |
                 +-------------------------------+
                 |                               |
                 |   [ Cuisinier ]  @ApplicationScoped
                 |   [ Restaurant ] @ApplicationScoped
                 |   [ Commande ]   @RequestScoped
                 |   [ Table ]      @SessionScoped
                 |   [ ChefItalien / ChefJaponais ]
                 +-------------------------------+
                              ^
                              | @Inject  (je DEMANDE, je ne fabrique pas)
                              |
                 +-------------------------------+
                 |          Serveur              |
                 |   @Inject Cuisinier;          |
                 +-------------------------------+
```

**À dire :** *« Le conteneur CDI est le cœur du système. Il crée automatiquement les
beans selon leur scope, et les injecte dans les classes qui les demandent avec `@Inject`.
Le serveur ne fabrique pas son cuisinier - il le demande, CDI le fournit. »*

---

## 2. Injection (@Inject) - la chaîne du restaurant

```
   Client (la requête HTTP)
        |
        v
   InjectionResource  --@Inject-->  Serveur  --@Inject-->  Cuisinier
        |                                                      |
        |  "je veux une pizza"                                 |
        +------------------------------------------------------+
                         le plat revient prepare
```

**À dire :** *« Le client ne va jamais en cuisine. Il demande au serveur, qui s'appuie
sur le cuisinier. Dans le code, personne n'écrit `new` : CDI fournit chaque maillon. »*

---

## 3. Les scopes (portées) - durée de vie

### @RequestScoped → la Commande (1 requête = 1 objet)

```
   Client
     |
     | Requete 1  -->  [ Commande A ]  -->  X (detruite)
     |
     | Requete 2  -->  [ Commande B ]  -->  X (detruite)
     |
     | Requete 3  -->  [ Commande C ]  -->  X (detruite)
```

**À dire :** *« Chaque requête crée une nouvelle commande (un nouveau ticket), détruite
juste après. Aucun partage entre les requêtes. »*

### @SessionScoped → la Table (1 client = 1 objet)

```
   Client connecte (1 session / 1 navigateur)
     |
     |----------------------|----------------------|
     v                      v                      v
   Requete 1            Requete 2              Requete 3
     \                     |                     /
      \                    |                    /
       \                   v                   /
        +------------> [ TABLE UNIQUE ] <------+
```

**À dire :** *« La table est créée une seule fois pour le client et reste la même
pendant toute sa visite (sa session). Toutes ses requêtes partagent la même table. »*

### @ApplicationScoped → le Restaurant (1 pour tout le monde)

```
   Client 1 --\
   Client 2 ---+--->  [ RESTAURANT UNIQUE ]   (partage par TOUS)
   Client 3 --/
```

**À dire :** *« Il n'y a qu'un seul restaurant, partagé par tous les clients de
l'application, pendant toute sa durée de vie. »*

---

## 4. Tableau comparatif des scopes

```
 Scope              Metaphore         Duree de vie         Partage
 -----------------  ----------------  -------------------  ---------------------
 @ApplicationScoped Le restaurant     Toute l'appli        OUI, par tous
 @SessionScoped     La table          Une session/client   OUI, par utilisateur
 @RequestScoped     La commande       Une requete HTTP     NON
 @Dependent         L'assiette        Le bean parent       NON (1 par injection)
```

**Phrase de synthèse :** *« @RequestScoped = jetable après chaque requête ;
@SessionScoped = conservé pour un utilisateur ; @ApplicationScoped = unique pour tout
le monde. »*

---

## 5. Qualifiers (@Qualifier) - choisir parmi plusieurs

```
              +---------- Chef (interface) ----------+
              |                                      |
        @Italien                               @Japonais
        ChefItalien                            ChefJaponais
              ^                                      ^
              |  @Inject @Italien                    |  @Inject @Japonais
              +------------- QualifiersResource ------+
```

**À dire :** *« Deux chefs, même métier (`Chef`). Sans qualifier, CDI ne saurait pas
lequel injecter - il y aurait ambiguïté. `@Italien` / `@Japonais` lèvent le doute. »*

---

## 6. Événements (@Observes) - découplage

```
   Serveur                              Cuisine
   EventsResource                       CuisineObserver
       |                                     ^
       | fire(CommandePassee)                | @Observes
       v                                     |
       +-------->  CONTENEUR CDI  -----------+
                 (transmet l'evenement)
```

**À dire :** *« Le serveur déclenche l'événement "commande passée". Il ne connaît pas la
cuisine : c'est CDI qui prévient l'observateur. Émetteur et récepteur sont découplés. »*

---

## 7. Phrase d'accroche / conclusion

> *« CDI sépare la **création** des objets de leur **utilisation**. Je ne fais plus de
> `new` : je déclare ce dont j'ai besoin avec `@Inject`, et le conteneur s'occupe de le
> créer, avec la bonne durée de vie (scope) et la bonne implémentation (qualifier).
> Résultat : un code plus propre, plus testable et plus flexible. »*
