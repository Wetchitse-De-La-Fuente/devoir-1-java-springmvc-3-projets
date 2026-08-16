# Vérification du livrable

Le dossier contient trois projets Maven WAR indépendants.

## Contrôles effectués

- présence du `pom.xml`, du README, du script SQL et du fichier `database.properties` ;
- présence des vues JSP/Tiles/Thymeleaf ;
- présence des classes Controller, Service, Repository, Entity et Configuration ;
- vérification XML des `pom.xml` et de `tiles.xml` ;
- contrôle d'équilibrage des accolades des sources Java ;
- contrôle des chemins des cinq captures référencées dans chaque README ;
- génération visuelle des captures à partir des gabarits finaux et du CSS de chaque application.

## Remarque d'exécution

Le livrable cible Java 11, Maven 3.x, Tomcat 9 et MySQL 8. L'environnement de génération du livrable ne contient pas Maven, donc la compilation Maven/Tomcat doit être exécutée sur la machine de remise avec les prérequis indiqués dans chaque README.
