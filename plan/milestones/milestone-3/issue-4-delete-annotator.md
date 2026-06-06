# Issue 4 — Suppression d'un Annotateur

## Description
Permettre à l'admin de supprimer un annotateur. **Les annotations existantes doivent être préservées** même si l'annotateur est supprimé (conformément à la conception préliminaire).

## Tâches
- [x] Implémenter la suppression (soft-delete ou hard-delete)
- [x] Préserver les annotations existantes de l'annotateur
- [x] Ajouter un modal de confirmation avant suppression
- [x] Mettre à jour la liste des annotateurs après suppression

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/controller/AnnotatorController.java` — Ajout de `POST /delete/{id}`
- `src/main/java/com/nlp/annotation/service/UserService.java` — Nullification des FK avant suppression
- `src/main/java/com/nlp/annotation/repository/AnnotationRepository.java` — Ajout de `nullifyAnnotatorByAnnotatorId()`
- `src/main/java/com/nlp/annotation/repository/AnnotationTaskRepository.java` — Ajout de `nullifyAnnotatorByAnnotatorId()`
- `src/main/java/com/nlp/annotation/domain/entity/Annotation.java` — FK `annotator_id` rendue nullable
- `src/main/java/com/nlp/annotation/domain/entity/AnnotationTask.java` — FK `annotator_id` rendue nullable

## Détails de l'implémentation

### Stratégie de suppression
- **Hard-delete** avec préservation des données : les FK `annotator_id` dans `annotations` et `annotation_tasks` sont mises à `NULL` avant la suppression du compte utilisateur
- Cela permet de conserver l'historique des annotations tout en supprimant le compte

### Flux de suppression
1. L'admin clique « Supprimer » dans la liste → modale de confirmation Bootstrap s'affiche
2. Confirmation → `POST /admin/annotators/delete/{id}`
3. `UserService.deleteAnnotator()` :
   - `AnnotationRepository.nullifyAnnotatorByAnnotatorId(id)` — délie les annotations
   - `AnnotationTaskRepository.nullifyAnnotatorByAnnotatorId(id)` — délie les tâches
   - `UserRepository.delete(user)` — supprime le compte
4. Redirection vers `/admin/annotators` avec message flash de succès

### Modale de confirmation
- Déjà implémentée dans `list.html` (Issue 1) avec JavaScript pour injecter dynamiquement le nom et l'ID de l'annotateur

## Statut
✅ Terminé
