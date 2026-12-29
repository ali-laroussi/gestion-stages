# Gestion des stages et du suivi des etudiants

Mini-projet Architectures logicielles evoluees : Framework Spring (IIT, A.U. 2026/2027).

L'application utilise Spring Boot, Spring MVC, Spring Data JPA et Thymeleaf. Elle expose aussi une API REST consommee par une interface HTML / JavaScript.

## Equipe

| Membre | Role |
|---|---|
| @HoucemElloumi01 | SSR et interface web |
| @ali-laroussi | API REST et interface JavaScript |
| @SametAla7 | Metier, persistance, tests, Docker et CI |

## Structure

```
src/main/java/tn/iit/stages/
  entity/
  repository/
  service/
  controller/mvc/
  controller/rest/
src/main/resources/
  templates/
  static/
Dockerfile
docker-compose.yml
```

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
