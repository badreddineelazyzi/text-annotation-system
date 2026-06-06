# Issue 3 — Modification d'un Annotateur

## Description
Permettre à l'admin de modifier les détails d'un annotateur via `/admin/annotators/edit/{id}`.

## Champs modifiables
- Username
- Email
- Réinitialisation du mot de passe

## Tâches
- [x] Créer le template `annotators/edit.html`
- [x] Implémenter l'endpoint GET (pré-remplir le formulaire)
- [x] Implémenter l'endpoint PUT/POST de mise à jour
- [x] Validation des données

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/controller/AnnotatorController.java` — Ajout de `GET /edit/{id}` et `POST /edit/{id}`
- `src/main/resources/templates/annotators/edit.html` — Formulaire pré-rempli avec les données existantes

## Détails de l'implémentation
- **GET /edit/{id}** : Charge l'utilisateur par ID via `UserService.findById()`, redirige vers la liste avec erreur si non trouvé
- **POST /edit/{id}** : Délègue à `UserService.updateAnnotator()` qui gère le BCrypt et les contrôles d'unicité
- **Mot de passe** : Champ optionnel — laisser vide pour conserver le mot de passe actuel (`UserService` skip si blank)
- **Validation** : Unicité username/email vérifiée uniquement si la valeur change + validation HTML5 côté client
- **UX** : Formulaire pré-rempli (`th:value`), badges lecture seule (rôle + date création), toggle mot de passe, spinner
- **Redirection** : Succès → `/admin/annotators` avec flash vert ; Erreur → retour au formulaire avec flash rouge

## Statut
✅ Terminé
