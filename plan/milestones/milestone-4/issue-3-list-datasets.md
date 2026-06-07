# Issue 3 — Liste des Datasets

## Description
Créer la page `/admin/datasets` affichant tous les datasets.

## Informations affichées
- Nom du dataset
- Description
- Nombre de textes
- Nombre d'annotateurs assignés
- Pourcentage de progression
- Actions (détails, supprimer)

## Tâches
- [x] Créer le template `datasets/list.html`
- [x] Implémenter le service de récupération des datasets
- [x] Calculer les statistiques (nb textes, progression)
- [x] Ajouter les liens vers les détails et la suppression

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/domain/dto/DatasetListDto.java` — Record DTO avec stats calculées
- `src/main/java/com/nlp/annotation/service/DatasetService.java` — Ajout de `getDatasetsList()` avec agrégation
- `src/main/java/com/nlp/annotation/controller/DatasetController.java` — Utilise `getDatasetsList()`
- `src/main/java/com/nlp/annotation/repository/TextPairRepository.java` — Ajout de `countByDatasetId()`
- `src/main/java/com/nlp/annotation/repository/AnnotationTaskRepository.java` — Ajout de stats par dataset
- `src/main/resources/templates/datasets/list.html` — Tableau enrichi avec stats et barre de progression
- `src/main/resources/static/css/datasets.css` — Ajout styles `.progress-cell`

## Détails de l'implémentation
- **DatasetListDto** : Record avec `textCount`, `annotatorCount`, `completedTasks`, `totalTasks` et méthode `progressPercent()`
- **Requêtes repository** : `countByDatasetId()`, `countByDatasetIdAndStatus()`, `countDistinctAnnotatorsByDatasetId()`
- **Progress bar** : Couleur dynamique — primary (<50%), info (50-99%), success (100%)
- **Tableau** : 8 colonnes (#, Name, Classes, Texts, Annotators, Progress, Created, Actions)

## Statut
✅ Terminé
