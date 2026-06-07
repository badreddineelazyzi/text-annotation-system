# Issue 5 — Suppression d'un Dataset

## Description
Permettre à l'admin de supprimer un dataset et ses données associées.

## Tâches
- [x] Implémenter la suppression en cascade (textes, tâches, annotations)
- [x] Ajouter un modal de confirmation
- [x] Supprimer le fichier uploadé du serveur
- [x] Rediriger vers la liste des datasets après suppression

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/service/DatasetService.java` — Ajout `deleteDataset()` avec cascade complète
- `src/main/java/com/nlp/annotation/controller/DatasetController.java` — Endpoint `POST /admin/datasets/delete/{id}`
- `src/main/java/com/nlp/annotation/repository/AnnotationRepository.java` — Ajout `deleteByDatasetId()`
- `src/main/java/com/nlp/annotation/repository/AnnotationTaskRepository.java` — Ajout `deleteByDatasetId()`
- `src/main/java/com/nlp/annotation/repository/TextPairRepository.java` — Ajout `deleteByDatasetId()`

## Détails de l'implémentation
- **Cascade ordonnée** :
  1. `annotations` (via JPQL `DELETE WHERE task.dataset.id`)
  2. `annotation_tasks` (via derived `deleteByDatasetId`)
  3. `text_pairs` (via derived `deleteByDatasetId`)
  4. `datasets` (via `delete(entity)`)
  5. Fichier uploadé supprimé du disque (avec gestion d'erreur silencieuse)
- **Modal** : Déjà en place dans `list.html` depuis Issue 3 (CSRF token inclus)
- **Redirection** : Vers `/admin/datasets` avec flash message succès/erreur
- **Robustesse** : L'échec de suppression du fichier disque ne fait pas échouer la transaction DB

## Statut
✅ Terminé
