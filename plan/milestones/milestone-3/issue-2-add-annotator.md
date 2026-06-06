# Issue 2 — Ajout d'un Annotateur

## Description
Créer un formulaire `/admin/annotators/add` pour ajouter un nouvel annotateur.

## Champs du formulaire
- Username
- Email
- Mot de passe

## Tâches
- [x] Créer le template `annotators/add.html`
- [x] Implémenter l'endpoint POST de création
- [x] Encoder le mot de passe avec BCrypt
- [x] Assigner automatiquement le rôle `ANNOTATOR_ROLE`
- [x] Validation des champs (username unique, email valide)

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/controller/AnnotatorController.java` — Ajout des endpoints `GET /add` et `POST /add`
- `src/main/resources/templates/annotators/add.html` — Formulaire Thymeleaf complet
- `src/main/resources/static/css/annotators.css` — Ajout des styles `.form-card`

## Détails de l'implémentation
- **Contrôleur** : `GET /admin/annotators/add` affiche le formulaire, `POST /admin/annotators/add` délègue à `UserService.createAnnotator()` 
- **Encodage** : Le mot de passe est encodé en BCrypt via le `PasswordEncoder` dans `UserService` (déjà en place depuis M2)
- **Rôle** : `Role.ANNOTATOR` est automatiquement assigné dans `UserService.createAnnotator()`
- **Validation** : Unicité username/email vérifiée dans `UserService.validateUniqueness()` + validation HTML5 côté client
- **UX** : Toggle visibilité mot de passe, spinner de chargement au submit, messages flash d'erreur/succès, badge rôle en lecture seule
- **Redirection** : Succès → `/admin/annotators` avec message flash vert ; Erreur → retour au formulaire avec message flash rouge

## Statut
✅ Terminé
