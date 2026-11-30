# Gestion des Stages et du Suivi des Étudiants (`gestion-stages`)

Mini-projet **Architectures logicielles évoluées : Framework Spring** (IIT — A.U. 2026/2027).  
Application web modulaire combinant une interface **SSR (Spring MVC + Thymeleaf)**, une **API REST** et une interface **CSR (Angular)** autour d'un cœur métier Spring Boot / Spring Data JPA, conteneurisée avec **Docker**.

---

## Équipe & Répartition des Rôles

| Membre GitHub | Rôle dans le projet | Périmètre technique |
| :--- | :--- | :--- |
| **@HoucemElloumi01** | **SSR & Interface Web** | Contrôleurs Spring MVC (`@Controller`), pages Thymeleaf, formulaires, validation & navigation |
| **@ali-laroussi** | **API REST & CSR (Angular)** | Contrôleurs REST (`@RestController`), DTO & Mappers, Swagger/OpenAPI, application **Angular** |
| **@SametAla7** | **Métier, Persistance & Intégration** | Entités JPA & relations, Repositories Spring Data, Services métier, tests de persistance, **Docker & Docker Compose** |

> [!NOTE]
> La répartition entre `@HoucemElloumi01` et `@SametAla7` peut être ajustée si vous préférez inverser les pôles SSR et Métier/Persistance. `@ali-laroussi` est assigné à la partie **API REST & CSR (Angular)**.

---

## Architecture Recommandée (en couches)

```text
gestion-stages/
├── backend/                     # Application Spring Boot (SSR + API REST + Métier + JPA)
│   └── src/main/java/com/iit/stages/
│       ├── config/              # CORS (Angular), OpenAPI, DataInitializer, profils
│       ├── domain/              # Entités JPA & Énumérations
│       ├── repository/          # Spring Data JPA Repositories
│       ├── service/             # Logique métier partagée (SSR & REST)
│       ├── dto/                 # DTOs & Mappers (exclusivement pour l'API REST)
│       ├── exception/           # @RestControllerAdvice (JSON) & @ControllerAdvice (SSR)
│       └── web/
│           ├── mvc/             # Contrôleurs Thymeleaf (@HoucemElloumi01)
│           └── rest/            # Contrôleurs REST /api/v1/** (@ali-laroussi)
├── frontend-angular/            # Application CSR Angular (@ali-laroussi)
├── docker/                      # Dockerfile & docker-compose.yml (@SametAla7)
├── docs/
│   └── SPRINT_PLAN.md           # Planification détaillée sur 4 sprints & assignation des tâches
└── rapport/                     # Rapport d'architecture (15-20 pages) & diagrammes UML
```

---

## Workflow GitHub Collaboratif

- **`main`** : branche stable de livraison (protégée, merges uniquement via Pull Request).
- **`develop`** : branche d'intégration continue des sprints.
- **`feature/sprint<N>-<auteur>-<sujet>`** : branches de travail individuelles (ex. `feature/sprint1-ali-setup-angular`, `feature/sprint2-houcem-admin-ssr`, `feature/sprint2-samet-services-admin`).

Consultez [CONTRIBUTING.md](CONTRIBUTING.md) pour les conventions de commits et de Pull Requests, et [docs/SPRINT_PLAN.md](docs/SPRINT_PLAN.md) pour la liste complète des tâches par sprint et par membre.
