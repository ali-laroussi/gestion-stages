# Planification des 4 Sprints & Assignation des Tâches

Projet : **Gestion des stages et du suivi des étudiants**  
Équipe : **@HoucemElloumi01**, **@ali-laroussi**, **@SametAla7**

---

## Vue d'ensemble des rôles

- **@HoucemElloumi01 — Pôle SSR & Interface Web** : Pages Thymeleaf, contrôleurs `@Controller` (Spring MVC), formulaires, validation côté serveur, navigation.
- **@ali-laroussi — Pôle API REST & CSR (Angular)** : Contrôleurs `@RestController`, DTO & Mappers, documentation OpenAPI/Swagger, application SPA **Angular** et intégration HTTP.
- **@SametAla7 — Pôle Métier, Persistance & Intégration** : Modélisation JPA et relations, Repositories Spring Data, Services métier, tests de persistance, conteneurisation Docker / Docker Compose.

---

## Sprint 1 — Fondations, Modèle & Contrats de Service

**Objectif :** Initialiser le dépôt, la structure Spring Boot en couches, le modèle JPA cœur et le projet Angular afin de permettre le travail parallèle dès le Sprint 2.

### Tâches @SametAla7 (Métier, Persistance & Intégration)
- [ ] Initialiser le projet Spring Boot dans `backend/` (Spring Web, Spring Data JPA, Thymeleaf, Validation, H2/PostgreSQL, Lombok ou Java Records).
- [ ] Configurer les profils `application-dev.yml` (H2/PostgreSQL local) et `application-docker.yml`.
- [ ] Modéliser les entités JPA cœur et leurs relations : `Student`, `Teacher`, `Company`, `Internship` + énumérations (`InternshipStatus`, `Role`).
- [ ] Créer les interfaces `Repository` correspondantes (`StudentRepository`, `TeacherRepository`, `CompanyRepository`, `InternshipRepository`).
- [ ] Définir les **interfaces de `Service`** (`StudentService`, `TeacherService`, `CompanyService`, `InternshipService`) pour débloquer les couches MVC et REST.
- [ ] Créer un `DataInitializer` (`CommandLineRunner`) pour insérer un jeu de données de test au démarrage en `dev`.

### Tâches @HoucemElloumi01 (SSR & Interface Web)
- [ ] Mettre en place l'architecture des vues Thymeleaf (`templates/layout/base.html`, fragments `navbar`, `sidebar`, `footer`).
- [ ] Intégrer un framework CSS (Bootstrap 5 ou Tailwind) et créer une charte visuelle cohérente pour les 3 espaces (Admin, Enseignant, Étudiant).
- [ ] Créer le contrôleur d'accueil `HomeController` et les pages de navigation principales SSR.
- [ ] Préparer les premiers templates de consultation en lecture seule (liste des stages / étudiants) branchés sur les interfaces de `Service`.

### Tâches @ali-laroussi (API REST & CSR Angular)
- [ ] Configurer `WebMvcConfigurer` pour le **CORS** (autoriser `http://localhost:4200` vers `/api/v1/**`).
- [ ] Configurer **Springdoc OpenAPI / Swagger UI** (`/swagger-ui.html`) et un `@RestControllerAdvice` global (format d'erreur JSON standardisé).
- [ ] Définir les premiers DTO (`StudentDto`, `TeacherDto`, `CompanyDto`, `InternshipDto`) et leurs mappers.
- [ ] Initialiser le workspace **Angular** dans `frontend-angular/` (Routing, `HttpClient`, intercepteur d'erreurs HTTP, services Angular de base et layout/navbar).

### Tâches communes (Rapport & Git)
- [ ] Rédiger la **Section 1 (Introduction & Cahier des charges)** et la **Section 2 (Architecture logicielle)** du rapport.
- [ ] Valider le workflow GitHub (branches `develop`, premières Pull Requests avec revue croisée).

---

## Sprint 2 — Module Administrateur Pédagogique & Gestion des Stages

**Objectif :** Livrer toutes les fonctionnalités de l'**Administrateur pédagogique** en SSR et en REST/Angular.

### Tâches @SametAla7 (Métier, Persistance & Intégration)
- [ ] Implémenter la logique métier complète des services `StudentServiceImpl`, `TeacherServiceImpl`, `CompanyServiceImpl`.
- [ ] Implémenter `InternshipServiceImpl` : création d'un stage, **affectation d'un enseignant encadrant à un étudiant**, association à une entreprise d'accueil, validation des règles métier (ex. éviter la double affectation active).
- [ ] Ajouter les requêtes JPQL / projections pour les **statistiques des stages** (par statut, par entreprise, par enseignant).
- [ ] Écrire les tests de persistance (`@DataJpaTest`) et tests unitaires des services Admin.

### Tâches @HoucemElloumi01 (SSR & Interface Web)
- [ ] Développer `AdminStudentController` & `AdminTeacherController` + pages Thymeleaf CRUD (liste, création, modification, suppression).
- [ ] Développer `AdminCompanyController` + pages Thymeleaf de gestion des entreprises d'accueil.
- [ ] Développer `AdminInternshipController` : formulaire d'affectation Enseignant ↔ Étudiant ↔ Entreprise avec validation `@Valid` et gestion des messages `BindingResult` / `RedirectAttributes`.
- [ ] Développer la vue SSR de consultation des stages et des statistiques.

### Tâches @ali-laroussi (API REST & CSR Angular)
- [ ] Développer les contrôleurs REST Admin : `StudentRestController`, `TeacherRestController`, `CompanyRestController`, `InternshipRestController` (`/api/v1/...`) avec codes HTTP corrects (`200`, `201`, `204`, `400`, `404`).
- [ ] Exposer les endpoints de statistiques (`/api/v1/internships/stats`).
- [ ] Développer dans **Angular** les modules/composants Admin : gestion étudiants, enseignants, entreprises, formulaire d'affectation et tableau de bord statistiques.

### Tâches communes (Rapport)
- [ ] Produire et commenter les diagrammes UML de la **Section 3** : diagramme de paquetages + diagrammes de classes par couche (`entity`, `repository`, `service`, `web`).

---

## Sprint 3 — Suivi Pédagogique : Modules Enseignant Encadrant & Étudiant Stagiaire

**Objectif :** Implémenter l'ensemble des fonctionnalités de suivi des stages pour l'**Enseignant encadrant** et l'**Étudiant stagiaire**.

### Tâches @SametAla7 (Métier, Persistance & Intégration)
- [ ] Modéliser les entités de suivi et leurs relations avec `Internship` :
  - `Milestone` (étapes de progression du stage + statut de validation)
  - `Meeting` (réunions de suivi : date, ordre du jour, compte-rendu)
  - `Observation` (observations et recommandations de l'encadrant)
  - `Deliverable` (livrables / liens et déclaration d'avancement de l'étudiant)
- [ ] Créer les repositories et services dédiés (`MilestoneService`, `MeetingService`, `ObservationService`, `DeliverableService`).
- [ ] Implémenter les règles métier de validation d'étape et de mise à jour d'avancement + tests de persistance et de service.

### Tâches @HoucemElloumi01 (SSR & Interface Web)
- [ ] Développer l'espace SSR **Enseignant encadrant** (`TeacherSpaceController`) :
  - Consulter les étudiants affectés
  - Planifier / gérer les réunions de suivi
  - Ajouter des observations et recommandations
  - Valider les étapes de progression du stage
- [ ] Développer l'espace SSR **Étudiant stagiaire** (`StudentSpaceController`) :
  - Consulter les informations détaillées de son stage
  - Déclarer l'avancement de ses travaux
  - Déposer les informations ou liens vers ses livrables
  - Consulter les observations de son encadrant

### Tâches @ali-laroussi (API REST & CSR Angular)
- [ ] Exposer les endpoints REST de suivi :
  - `/api/v1/teachers/{id}/internships`
  - `/api/v1/internships/{id}/meetings`
  - `/api/v1/internships/{id}/observations`
  - `/api/v1/internships/{id}/milestones/{milestoneId}/validate`
  - `/api/v1/internships/{id}/deliverables` et mise à jour d'avancement
- [ ] Créer les DTO Request/Response avec annotations `jakarta.validation` (`@NotBlank`, `@NotNull`, `@URL`...).
- [ ] Développer dans **Angular** les espaces **Enseignant encadrant** et **Étudiant stagiaire** (vues détaillées, formulaires réactifs, suivi de progression, dépôt de livrables).

### Tâches communes (Rapport)
- [ ] Produire et commenter les **diagrammes de séquence UML** (un scénario SSR + un scénario CSR) et rédiger la **Section 4 (Réalisation technique)** du rapport.

---

## Sprint 4 — Dockerisation, Tests d'Intégration, Qualité & Livrables

**Objectif :** Finaliser la qualité applicative, déployer avec Docker Compose, livrer le rapport (15–20 pages) et la vidéo de présentation.

### Tâches @SametAla7 (Métier, Persistance & Intégration)
- [ ] Rédiger le `Dockerfile` multi-stage pour le backend Spring Boot.
- [ ] Rédiger `docker-compose.yml` orchestrant la base de données (PostgreSQL ou MySQL), le backend Spring Boot et le frontend Angular (via Nginx ou build dédié).
- [ ] Écrire les tests d'intégration bout-en-bout (`@SpringBootTest`) et vérifier le démarrage complet via `docker compose up --build`.
- [ ] Rédiger la **Section 6 (Tests et déploiement)** du rapport (diagramme de déploiement UML commenté + procédure d'installation).

### Tâches @HoucemElloumi01 (SSR & Interface Web)
- [ ] Mettre en place `@ControllerAdvice` dédié aux vues SSR et des pages d'erreur propres (`error/404.html`, `error/400.html`, `error/500.html`).
- [ ] Écrire les tests `MockMvc` pour les contrôleurs MVC Thymeleaf.
- [ ] Vérifier l'ergonomie, la cohérence des formulaires et participer à la rédaction des sections SSR et Collaboration GitHub du rapport.

### Tâches @ali-laroussi (API REST & CSR Angular)
- [ ] Écrire les tests `MockMvc` pour les contrôleurs REST (cas nominaux + erreurs de validation `400` + ressources introuvables `404`).
- [ ] Finaliser la gestion des erreurs HTTP, les notifications/toasts et les états de chargement dans **Angular**.
- [ ] Documenter l'API REST (captures Swagger + tableau des endpoints) et la partie Angular CSR pour la **Section 4** du rapport.

### Tâches communes (Livraison finale)
- [ ] Effectuer le merge final de `develop` vers `main` via Pull Request et documenter la **Section 5 (Collaboration GitHub, PR et résolution d'un conflit)**.
- [ ] Relire et finaliser le **rapport d'architecture (15 à 20 pages hors annexes)** avec commentaires justificatifs sous chaque diagramme UML.
- [ ] Préparer le scénario de démonstration et enregistrer la **vidéo de présentation** (SSR + Angular CSR + Swagger + Docker).
