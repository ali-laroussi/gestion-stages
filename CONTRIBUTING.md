# Guide de Collaboration Git & GitHub

## 1. Branches
- `main` : version stable et livrable uniquement. Aucun commit direct sur `main`.
- `develop` : branche d'intégration des fonctionnalités validées pour chaque sprint.
- `feature/sprint<num>-<membre>-<description>` : branche de travail pour une tâche donnée.
  - Exemples :
    - `feature/sprint1-samet-jpa-entities`
    - `feature/sprint1-houcem-thymeleaf-layout`
    - `feature/sprint1-ali-angular-init`

## 2. Conventions de Commits
Utiliser un format clair et homogène (utile pour la section Collaboration du rapport) :
- `feat: ...` (nouvelle fonctionnalité)
- `fix: ...` (correction de bug)
- `docs: ...` (rapport, README, diagrammes)
- `test: ...` (tests unitaires, `@DataJpaTest`, `MockMvc`)
- `chore: ...` (Docker, configuration Maven/Angular)

## 3. Pull Requests & Revue de Code
1. Mettre à jour sa branche par rapport à `develop` avant d'ouvrir une PR : `git pull origin develop`.
2. Ouvrir une PR vers `develop` en remplissant le template `.github/PULL_REQUEST_TEMPLATE.md`.
3. Demander la revue d'au moins **1 autre membre** de l'équipe.
4. En cas de conflit lors d'un merge, conserver une trace (capture d'écran ou explication) pour illustrer la **Section 5 : Collaboration et intégration** du rapport.
