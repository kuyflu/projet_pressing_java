# Projet TP Pressing (Java)

## Contexte et Objectifs
Ce projet a été réalisé dans le cadre du TP de Conception et Programmation Objet. Il modélise le système de gestion d'un pressing (gestion des clients, des dépôts et des différents types de prestations).

## Architecture du projet
Le code source se trouve dans le dossier `src/tppressing` et s'articule autour des classes suivantes :
- `TPPressing.java` : Classe principale contenant la méthode `main` et les scénarios de test.
- `Client.java` : Représente un client du pressing.
- `Depot.java` : Gère les dépôts effectués par les clients.
- `Etablissement.java` : Centralise la gestion du pressing.
- `Prestation.java` : Classe mère abstraite définissant une prestation.
- `PrestationStandard.java`, `PrestationExpress.java`, `PrestationIntensive.java` : Sous-classes spécialisées.

## Comment ouvrir et exécuter le projet
1. Cloner le dépôt ou télécharger les fichiers sources.
2. Ouvrir le dossier du projet dans **Visual Studio Code** (avec l'extension *Extension Pack for Java* installée).
3. Ouvrir le fichier `src/tppressing/TPPressing.java`.
4. Cliquer sur **Run** au-dessus de la méthode `main` (ou exécuter `javac` puis `java` depuis le terminal).

## Technologies utilisées
- **Langage :** Java
- **IDE :** Visual Studio Code
- **Gestion de versions :** Git & GitHub
