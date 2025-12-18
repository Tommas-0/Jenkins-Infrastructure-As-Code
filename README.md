# 🤖 Jenkins as Code avec Marvin

[![Jenkins](https://img.shields.io/badge/Jenkins-D24939?style=for-the-badge&logo=jenkins&logoColor=white)](https://www.jenkins.io/)
[![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://www.docker.com/)
[![Groovy](https://img.shields.io/badge/Groovy-4298B8?style=for-the-badge&logo=apachegroovy&logoColor=white)](https://groovy-lang.org/)

Un projet pour configurer et exécuter une instance complète de Jenkins CI/CD en utilisant une approche "Infrastructure as Code", sur le thème de Marvin d'Epitech.

## ✨ Description

Ce dépôt contient tous les fichiers nécessaires pour construire et exécuter une instance Jenkins pré-configurée à l'aide de Docker. L'ensemble de la configuration, des paramètres système et de la sécurité jusqu'aux jobs, est défini sous forme de code, rendant l'installation automatisée, reproductible et versionnée.

Ce projet s'appuie sur :
*   **Docker** pour créer un environnement cohérent et isolé.
*   Le plugin **Jenkins Configuration as Code (JCasC)** pour gérer la configuration du système Jenkins via un fichier YAML.
*   Le plugin **Job DSL** pour définir les jobs Jenkins de manière programmatique à l'aide d'un script Groovy.

## 🚀 Fonctionnalités Clés

*   **Installation Automatisée**: Démarrez une instance Jenkins entièrement configurée avec une seule commande.
*   **Configuration as Code**: Toutes les configurations système sont définies dans `my_marvin.yml`, y compris les utilisateurs et les paramètres de sécurité.
*   **Provisionnement Dynamique des Jobs**: Les jobs sont définis dans `job_dsl.groovy`, permettant une création et une modélisation faciles des pipelines CI/CD.
*   **Sécurité Basée sur les Rôles**: Des utilisateurs et des rôles pré-configurés fournissent un système de contrôle d'accès sécurisé basé sur des autorisations.
*   **Thème "Marvin" Personnalisé**: Un message système thématique et amusant pour accueillir les utilisateurs.

## 🛠️ Démarrage

### Prérequis

*   [Docker](https://docs.docker.com/get-docker/)
*   [Docker Compose](https://docs.docker.com/compose/install/)

### Installation & Utilisation

1.  **Clonez le dépôt :**
    ```sh
    git clone <votre-url-de-dépôt>
    cd Jenkins-Infrastructure-As-Code
    ```

2.  **Lancez l'instance Jenkins :**
    ```sh
    docker-compose up --build -d
    ```
    Jenkins va démarrer et appliquer automatiquement les configurations des fichiers YAML et Groovy. Cela peut prendre quelques minutes lors du premier lancement.

3.  **Accédez à Jenkins :**
    *   Ouvrez votre navigateur et naviguez vers [http://localhost:8080](http://localhost:8080).
    *   Vous pouvez vous connecter avec l'un des utilisateurs pré-configurés. Par exemple :
        *   **Nom d'utilisateur :** `chocolateen`
        *   **Mot de passe :** `root` (tel que défini dans `docker-compose.yml`)

4.  **Arrêtez l'instance :**
    ```sh
    docker-compose down
    ```
    Vos données seront conservées dans un volume Docker nommé `jenkins_home`.

## ⚙️ Détails de la Configuration

*   **`Dockerfile`**: Définit l'image Jenkins, en installant les plugins nécessaires comme JCasC et Job DSL.
*   **`docker-compose.yml`**: Orchestre le service Jenkins et injecte les mots de passe des utilisateurs en tant que variables d'environnement.
*   **`my_marvin.yml`**: Le fichier principal de JCasC. Il configure le message système, le domaine de sécurité (utilisateurs) et la stratégie d'autorisation (rôles et permissions).
*   **`job_dsl.groovy`**: Un script Job DSL qui crée les jobs d'amorçage (`seed jobs`). Ce script est automatiquement chargé par Jenkins au démarrage.
