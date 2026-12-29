# Gestion des stages et du suivi des etudiants

Mini-projet Architectures logicielles evoluees : Framework Spring (IIT, A.U. 2026/2027).

L'application utilise Spring Boot, Spring MVC, Spring Data JPA et Thymeleaf. Elle expose aussi une API REST consommee par une interface HTML / JavaScript.

## Equipe

| Membre | Role |
|---|---|
| @HoucemElloumi01 | SSR et interface web |
| @ali-laroussi | API REST et interface JavaScript |
| @SametAla7 | Metier, persistance, tests, Docker et CI |

## Structure actuelle

```
src/main/java/tn/iit/stages/
  entity/          etudiant 3
  repository/      etudiant 3
  service/         etudiant 3
  controller/mvc/  etudiant 1
  controller/rest/ etudiant 2
src/main/resources/
  templates/       etudiant 1
  static/          etudiant 2
Dockerfile
docker-compose.yml
```

Cette branche contient pour l'instant le travail de l'etudiant 3 : modele JPA, repositories, services, tests, Docker et CI.

## Tests

```bash
mvn test
```

## Docker

```bash
docker compose up --build
```

## Branches

- `main` : version stable
- `develop` : integration
- `feature/...` : travail individuel
