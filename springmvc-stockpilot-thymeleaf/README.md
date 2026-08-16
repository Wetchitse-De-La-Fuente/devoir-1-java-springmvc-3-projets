# StockPilot

> Mini-application réalisée pour le devoir **Spring MVC** à partir des ressources du cours.

## 1. Présentation

**StockPilot** est une application de gestion de stock et de traçabilité des entrées/sorties. L'objectif est de démontrer une application MVC complète avec persistance MySQL, séparation Controller / Service / Repository, vues côté serveur et interface CSS responsive.

### Technologies

- Java 11
- Maven 3.x
- Spring Web MVC 5.2.22.RELEASE
- Hibernate ORM 5.4.10.Final + JPA 2.2
- MySQL 8
- Tomcat 9
- Thymeleaf 3 + Spring integration
- CSS responsive sans framework obligatoire

Le choix de Java 11 / Tomcat 9 / Spring 5 suit l'environnement fourni dans les dépôts de cours.

## 2. Fonctionnalités

- Dashboard de stock
- CRUD produits
- Prix unitaire, seuil d'alerte et quantité
- Alertes automatiques de stock bas
- Entrées et sorties de stock transactionnelles
- Historique des mouvements
- Calcul de la valeur totale du stock

## 3. Architecture

```text
src/main/java/com/wetchitse/stockpilot/
├── bootstrap/
├── config/
├── controller/
├── entity/         # Product, StockMovement
├── repository/
└── service/
src/main/webapp/WEB-INF/templates/
├── fragments/
├── products/
├── movements/
└── dashboard.html
```

Le navigateur appelle un **Controller Spring MVC**. Le Controller délègue la logique au **Service**. Le Service travaille avec le **Repository/DAO**, qui utilise JPA/Hibernate pour communiquer avec MySQL. Le Controller place enfin les données dans le `Model`, puis la vue les affiche.

## Routes principales

| Méthode | Route | Rôle |
|---|---|---|
| GET | `/` ou `/dashboard` | Dashboard |
| GET | `/products` | Liste des produits |
| GET | `/products/new` | Nouveau produit |
| GET | `/products/edit/{id}` | Modifier un produit |
| POST | `/products/save` | Enregistrer un produit |
| POST | `/products/delete/{id}` | Supprimer un produit |
| GET | `/movements` | Historique des mouvements |
| GET | `/movements/new` | Nouveau mouvement |
| POST | `/movements/save` | Entrée / sortie de stock |

## 4. Configuration de la base de données

La configuration se trouve dans `src/main/resources/database.properties` :

```properties
db.url=jdbc:mysql://localhost:3306/stockpilot_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.username=root
db.password=root
hibernate.hbm2ddl.auto=update
```

### Option A — MySQL installé localement

1. Démarrer MySQL 8.
2. Exécuter `database.sql` ou laisser le paramètre `createDatabaseIfNotExist=true` créer la base.
3. Adapter `db.username` et `db.password` si nécessaire.

### Option B — MySQL avec Docker

```bash
docker compose up -d
```

Le fichier `docker-compose.yml` démarre MySQL avec `root/root` sur le port `3306`.

## 5. Installation et exécution

Prérequis : **JDK 11**, **Maven 3.x**, **Tomcat 9**, **MySQL 8**.

```bash
git clone <URL-DE-VOTRE-REPOSITORY>
cd springmvc-stockpilot-thymeleaf
mvn clean package
```

Le WAR généré se trouve dans `target/`. Déployez-le dans Tomcat 9 (`webapps/`) ou configurez Tomcat directement dans IntelliJ IDEA / Eclipse.

URL typique :

```text
http://localhost:8080/springmvc-stockpilot-thymeleaf/
```

> Le nom exact du contexte dépend du nom du WAR ou de la configuration Tomcat.

## 6. Explication du code

### Initialisation Spring MVC

`MyServletInitializer` remplace un `web.xml` volumineux. Il déclare le contexte racine (persistance/services), le contexte MVC (controllers/vues) et mappe le `DispatcherServlet` sur `/`.

![Initialisation et configuration](docs/screenshots/code-config.png)

### Controller

Le Controller expose les routes HTTP, prépare le `Model` et redirige après les opérations d'écriture pour éviter les doubles soumissions de formulaire.

![Controller principal](docs/screenshots/code-controller.png)

### Persistance

`PersistenceConfig` crée le `DataSource`, l'`EntityManagerFactory` Hibernate et le `JpaTransactionManager`. Le schéma est créé ou mis à jour automatiquement grâce à `hibernate.hbm2ddl.auto=update`.

### Thymeleaf

Les templates utilisent les attributs `th:text`, `th:each`, `th:href`, `th:action`, `th:object` et `th:field`. Un fragment `fragments/layout.html` centralise la navigation. Contrairement aux JSP, les fichiers restent du HTML lisible et Thymeleaf remplace les données au rendu serveur.

## 7. Captures d'écran de l'interface

### Dashboard

![Dashboard](docs/screenshots/dashboard.png)

Le dashboard présente les indicateurs principaux et les données les plus utiles dès l'arrivée de l'utilisateur.

### Liste / gestion

![Liste](docs/screenshots/list.png)

Cette vue montre la lecture des données MySQL et les actions CRUD disponibles.

### Formulaire

![Formulaire](docs/screenshots/form.png)

Le formulaire permet d'ajouter ou de modifier une donnée métier. Les champs sont envoyés au Controller puis persistés via le Service et le Repository.

## 8. Jeu de données de démonstration

Une classe `bootstrap/DataInitializer.java` ajoute quelques données uniquement lorsque la base est vide. Cela permet d'obtenir directement une interface démontrable après le premier lancement.

## 9. Commandes Git pour la remise

```bash
git init
git add .
git commit -m "Devoir Spring MVC - StockPilot"
git branch -M main
git remote add origin <URL-DE-VOTRE-REPOSITORY>
git push -u origin main
```

## 10. Points vérifiés

- [x] Architecture Spring MVC
- [x] Connexion MySQL
- [x] Hibernate / JPA
- [x] CRUD fonctionnel
- [x] Vues côté serveur
- [x] CSS responsive et personnalisé
- [x] Données de démonstration
- [x] Documentation détaillée
- [x] Captures de code
- [x] Captures d'interface

## Ressources de cours utilisées

- Repository Spring MVC : https://github.com/ngorseck/springMVC
- Mini-projet Spring MVC : https://github.com/ngorseck/miniprojetspringmvc/tree/main
- Modèle de documentation README : https://github.com/ngorseck/hexagonal

Ces ressources servent de référence pour l'environnement Java 11 / Tomcat 9 / Maven, l'organisation d'un projet Spring MVC et le niveau de détail attendu dans la documentation.
