# Gestion Voyage

Une application web de gestion de voyages développée avec Spring Boot (Java) et Thymeleaf.

## Fonctionnalités Principales

- **Utilisateurs :** Inscription, connexion, consultation des voyages disponibles, réservation de voyages, paiement.
- **Administrateur :** Tableau de bord, gestion des voyages (ajout, modification, suppression), gestion des réservations et des paiements, gestion des utilisateurs.
- **Initialisation automatique :** Lors du premier lancement, l'application crée automatiquement un compte Administrateur par défaut et peuple la base de données avec quelques voyages de démonstration.

## Prérequis

Pour exécuter ce projet localement, vous devez avoir installé :

- **Java Development Kit (JDK) 21** ou supérieur.
- **MySQL Server** (pour la base de données).
- **Maven** (bien qu'un wrapper Maven `mvnw` soit inclus dans le projet).

## Configuration de la Base de Données

Avant de lancer l'application, vous devez configurer la connexion à votre base de données MySQL.

1. Créez une base de données dans MySQL, par exemple : `voyage_db`.
2. Ouvrez le fichier de configuration `src/main/resources/application.properties`.
3. Mettez à jour les informations de connexion avec vos propres identifiants MySQL (nom d'utilisateur, mot de passe, URL de la base de données).

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/voyage_db?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=votre_nom_utilisateur_mysql
spring.datasource.password=votre_mot_de_passe_mysql
```

*(L'application utilise Hibernate pour générer automatiquement les tables dans la base de données lors du premier lancement).*

## Comment Lancer l'Application

Vous pouvez lancer l'application en utilisant le wrapper Maven inclus. Ouvrez un terminal à la racine du projet et exécutez l'une des commandes suivantes :

**Sur Windows :**
```bash
.\mvnw spring-boot:run
```

**Sur Linux/macOS :**
```bash
./mvnw spring-boot:run
```

Une fois l'application démarrée, ouvrez votre navigateur et allez à l'adresse :
**http://localhost:8080**

## Comptes par défaut

Lors du premier démarrage, un compte administrateur est créé automatiquement si la base de données est vide. (Les identifiants dépendent de l'implémentation dans `UserService.createAdminIfNotExists()`, vérifiez le code ou la console pour les détails, généralement `admin` / `admin`).

L'application chargera également une liste de voyages de démonstration pour que vous puissiez tester les fonctionnalités immédiatement.

## Technologies Utilisées

- **Backend :** Java 21, Spring Boot 3, Spring Data JPA, Spring Security
- **Base de données :** MySQL
- **Frontend :** HTML, Thymeleaf, CSS (Tailwind CSS possiblement, via les classes utilitaires)
- **Outil de build :** Maven
