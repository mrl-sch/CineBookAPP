<div align="center">

<img src="WebAppCinebook/src/main/resources/static/img/Cinebook.png" alt="CineBook" width="160">

# CineBook

**Réservation de places de cinéma, construite en microservices Spring Boot.**

Projet de fin d'année : parcourir les films à l'affiche, réserver une séance, laisser un avis.

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0-6DB33F?logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.1-6DB33F?logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-7-47A248?logo=mongodb&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)

[Fonctionnalités](#fonctionnalités) · [Architecture](#architecture) · [Sécurité](#sécurité) · [Lancer le projet](#lancer-le-projet) · [Tests](#tests)

</div>

---

## Aperçu

| Accueil | Fiche film |
|---|---|
| ![Accueil](docs/screenshots/accueil.png) | ![Fiche film](docs/screenshots/film.png) |

| Réservation | Espace admin |
|---|---|
| ![Réservation](docs/screenshots/reservation.png) | ![Admin](docs/screenshots/admin.png) |

## Fonctionnalités

**Visiteur**
- Parcourir les films à l'affiche et les cinémas
- Consulter la fiche d'un film : synopsis, séances, avis et note moyenne
- Créer un compte

**Utilisateur connecté**
- Réserver une séance (6 places maximum, uniquement si la séance n'a pas commencé)
- Voir ses réservations à venir et passées, annuler une réservation
- Noter un film de 1 à 5 étoiles et laisser un commentaire
- Gérer son compte

**Admin cinéma**
- Accès à `/admin` réservé au rôle `ADMIN_CINEMA`
- Liste des films ; ajout de films et de séances en cours de développement

## Architecture

Le site ne parle jamais directement à une base de données : il passe par des microservices, qui se trouvent entre eux grâce à **Consul** et s'appellent avec **OpenFeign**.

```mermaid
flowchart LR
    U([Navigateur]) --> W[WebAppCinebook<br/>:8090<br/>Thymeleaf + Security]

    W --> A[AuthMS<br/>:8085]
    W --> C[CatalogMS<br/>:8086]
    W --> R[ReservationMS<br/>:8087]
    W --> V[ReviewMS<br/>:8088]

    C --> A
    R --> A
    A --> M[(MySQL)]
    V --> G[(MongoDB)]

    K{{Consul<br/>:8500}} -.service discovery.- W & A & C & R & V
```

| Service | Port | Rôle | Stockage |
|---|---|---|---|
| **WebAppCinebook** | 8090 | Interface web (Thymeleaf), connexion, contrôle d'accès | — |
| **AuthMS** | 8085 | Couche données : utilisateurs, films, salles, séances, réservations | MySQL |
| **CatalogMS** | 8086 | API catalogue : films, séances, salles, cinémas | via AuthMS |
| **ReservationMS** | 8087 | Règles métier de réservation et d'annulation | via AuthMS |
| **ReviewMS** | 8088 | Avis et notes des films | MongoDB |
| **Consul** | 8500 | Annuaire des services | — |

**Pourquoi deux bases ?** Les données du cinéma (films, séances, réservations) sont relationnelles et liées entre elles : MySQL. Les avis sont des documents indépendants, sans jointure : MongoDB.

### Stack

| Domaine | Technologies |
|---|---|
| Back-end | Java 17, Spring Boot 4, Spring Data JPA, Spring Data MongoDB, Bean Validation |
| Microservices | Spring Cloud Consul (discovery), OpenFeign |
| Front-end | Thymeleaf, HTML, CSS (mobile first) |
| Sécurité | Spring Security, BCrypt |
| Conteneurs | Jib (images sans Dockerfile), Docker Compose |
| Qualité | JUnit 5, Mockito, JaCoCo |

## Sécurité

| Risque | Protection |
|---|---|
| Vol de mots de passe | Hachage **BCrypt** : aucun mot de passe n'est stocké en clair |
| Accès à une page interdite | **Spring Security** avec trois rôles (`USER`, `ADMIN_CINEMA`, `SUPER_ADMIN`). Les règles sont centralisées par URL dans `Config.java` ; un utilisateur qui tape `/admin` reçoit une page 403 |
| Formulaire envoyé depuis un autre site (CSRF) | Jeton CSRF ajouté automatiquement par Spring Security à chaque formulaire `th:action` |
| Données invalides | Validation côté serveur (`@NotBlank`, `@Min`, `@Max`) sur les requêtes, en plus des contrôles HTML |
| Réservation abusive | Règles métier dans ReservationMS : 6 places maximum, impossible de réserver une séance commencée |
| Secrets dans le code | Identifiants de base de données lus depuis des **variables d'environnement** (`.env` non versionné, `.env.example` fourni) |
| Erreurs techniques exposées | `GlobalExceptionHandler` + page `error.html` : l'utilisateur voit un message clair, jamais une stack trace |

## Lancer le projet

### Prérequis

- Java 17
- Docker et Docker Compose

### 1. Configurer les variables

```bash
cp .docker/.env.example .docker/.env
# puis choisir un mot de passe pour DB_PASSWORD
```

### 2a. Tout lancer avec Docker

Construire les images (Jib, pas besoin de Dockerfile) :

```bash
for ms in AuthMS CatalogMS ReservationMS ReviewMS WebAppCinebook; do
  (cd $ms && ./mvnw -q compile jib:dockerBuild)
done
```

Démarrer :

```bash
cd .docker
docker compose up -d
```

### 2b. Ou lancer les services depuis l'IDE

```bash
cd .docker
docker compose up -d mysql mongo consul
```

Puis démarrer chaque service avec la variable `DB_PASSWORD` (même valeur que dans `.env`) :

```bash
cd AuthMS && DB_PASSWORD=<mot-de-passe> ./mvnw spring-boot:run
```

### 3. Ouvrir l'application

| Quoi | URL |
|---|---|
| Site | http://localhost:8090 |
| Consul (services inscrits) | http://localhost:8500 |

Pour tester l'espace admin, passer un compte en admin :

```sql
UPDATE `user` SET role = 'ADMIN_CINEMA' WHERE email = 'vous@exemple.fr';
```

puis se reconnecter.

## Tests

```bash
cd ReviewMS
./mvnw verify
```

Le rapport de couverture JaCoCo est généré dans `ReviewMS/target/site/jacoco/index.html`.

## Structure du dépôt

```
CineBook/
├── .docker/            docker-compose, configuration commune, .env.example
├── AuthMS/             couche données MySQL (JPA)
├── CatalogMS/          API catalogue
├── ReservationMS/      règles de réservation
├── ReviewMS/           avis (MongoDB) + tests et JaCoCo
└── WebAppCinebook/     site Thymeleaf, Spring Security, clients Feign
```

## Pistes d'amélioration

- Terminer l'espace admin : ajout de films et de séances
- Sécuriser les appels entre microservices (jeton JWT ou API Gateway)
- Étendre les tests et la couverture aux autres services
- Pipeline CI (GitHub Actions) : build, tests et images à chaque push

---

<div align="center">

Projet de fin d'année réalisé par [mrl-sch](https://github.com/mrl-sch)

</div>
