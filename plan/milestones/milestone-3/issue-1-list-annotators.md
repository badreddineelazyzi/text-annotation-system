# Issue 1 — Liste des Annotateurs

## Description
Créer la page `/admin/annotators` affichant tous les comptes annotateurs.

## Colonnes du tableau
- Username
- Email
- Date de création
- Nombre de tâches assignées
- Actions (modifier, supprimer)

## Tâches
- [x] Créer le contrôleur `AnnotatorController`
- [x] Créer le service `AnnotatorService`
- [x] Créer le template Thymeleaf `annotators/list.html`
- [x] Afficher le tableau avec les données

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/domain/dto/AnnotatorDto.java` — Record DTO (id, username, email, createdAt, taskCount)
- `src/main/java/com/nlp/annotation/service/AnnotatorService.java` — Service fetching annotators with task counts
- `src/main/java/com/nlp/annotation/controller/AnnotatorController.java` — Serves `GET /admin/annotators`
- `src/main/java/com/nlp/annotation/repository/AnnotationTaskRepository.java` — Added `countByAnnotatorId()`
- `src/main/resources/templates/annotators/list.html` — Full Thymeleaf list page
- `src/main/resources/static/css/annotators.css` — Premium page styles
- `src/main/resources/templates/layout/base.html` — Role-aware navbar updated

## Détails de l'implémentation
- **AnnotatorDto** : Java record projetant les données annotateur + comptage de tâches
- **AnnotatorService** : Récupère tous les utilisateurs avec `Role.ANNOTATOR`, calcule le nombre de tâches via `countByAnnotatorId()`
- **AnnotatorController** : Contrôleur admin sur `/admin/annotators`, passe la liste au modèle Thymeleaf
- **list.html** : Tableau responsive avec avatar initiales, badge compteur de tâches, boutons d'action (modifier/supprimer), état vide illustré, modale de confirmation de suppression
- **base.html** : Navbar dynamique par rôle (liens Admin/Annotateur), badge nom d'utilisateur, bouton Logout

## Statut
✅ Terminé
