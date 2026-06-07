# Issue 4 — Page de Détails d'un Dataset

## Description
Créer la page `/admin/datasets/{id}` montrant les informations complètes d'un dataset.

## Sections
- Métadonnées (nom, description, classes)
- Tableau des textes/paires de textes contenus
- Liste des annotateurs assignés avec statistiques de progression
- Bouton pour désaffecter un annotateur (**sans supprimer ses annotations existantes**)

## Tâches
- [x] Créer le template `datasets/detail.html`
- [x] Afficher les métadonnées du dataset
- [x] Paginer le tableau des textes
- [x] Afficher la progression par annotateur
- [x] Implémenter la désaffectation d'annotateur

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/domain/dto/AnnotatorProgressDto.java` — DTO progression par annotateur
- `src/main/java/com/nlp/annotation/service/DatasetService.java` — Ajout `getTextPairsPage()`, `getAnnotatorProgress()`, `unassignAnnotator()`
- `src/main/java/com/nlp/annotation/controller/DatasetController.java` — Endpoints GET /{id} et POST /{id}/unassign/{annotatorId}
- `src/main/java/com/nlp/annotation/repository/TextPairRepository.java` — Ajout `findByDatasetId(Pageable)`
- `src/main/java/com/nlp/annotation/repository/AnnotationTaskRepository.java` — Stats par annotateur + désaffectation par dataset
- `src/main/resources/templates/datasets/detail.html` — Template complet avec 3 sections
- `src/main/resources/static/css/datasets.css` — Styles sections détail, metadata, pagination, avatar, modal

## Détails de l'implémentation
- **Métadonnées** : Nom, date de création, nombre total de textes, badges des classes
- **Annotateurs** : Tableau avec avatar initial, barre de progression, completed/total, bouton Unassign
- **Textes** : Tableau paginé (20 par page) avec text1, text2, indication "single text" quand text2 est null
- **Pagination** : Navigation prev/next avec numéros de page, style vert cohérent
- **Désaffectation** : `POST /{id}/unassign/{annotatorId}` met l'FK annotator_id à NULL, préserve les annotations
- **CSRF** : Token inclus dans le modal de confirmation

## Statut
✅ Terminé
