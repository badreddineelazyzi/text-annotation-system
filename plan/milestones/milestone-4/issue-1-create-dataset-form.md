# Issue 1 — Formulaire de Création de Dataset

## Description
Créer la page `/admin/datasets/create` permettant d'importer un dataset.

## Champs du formulaire
- Nom du dataset
- Upload de fichier (CSV ou JSON)
- Liste des classes possibles séparées par `;` (ex: `similar;not similar`)
- Description (optionnelle)

## Tâches
- [x] Créer le template `datasets/create.html`
- [x] Implémenter le contrôleur `DatasetController`
- [x] Gérer l'upload de fichier (multipart)
- [x] Valider les champs du formulaire
- [x] Stocker le fichier et créer l'entité Dataset

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/service/DatasetService.java` — Service de gestion des datasets (upload, stockage, CRUD)
- `src/main/java/com/nlp/annotation/controller/DatasetController.java` — Contrôleur admin avec endpoints list/create
- `src/main/resources/templates/datasets/create.html` — Formulaire de création avec upload zone
- `src/main/resources/templates/datasets/list.html` — Page de liste des datasets (landing page après création)
- `src/main/resources/static/css/datasets.css` — Styles premium pour les pages datasets
- `src/main/resources/application.properties` — Ajout config multipart (50MB max) et chemin de stockage

## Détails de l'implémentation
- **Upload** : Fichiers stockés sur disque dans `uploads/datasets/` avec noms UUID pour éviter les collisions
- **Validation** : Extension fichier (CSV/JSON uniquement), champs obligatoires, classes non vides
- **UX** : Zone d'upload interactive avec aperçu fichier (nom + taille), prévisualisation live des classes en badges, compteur de caractères sur la description, spinner de soumission
- **Sécurité** : CSRF token automatique via `th:action`, multipart config dans `application.properties`
- **Redirection** : Succès → `/admin/datasets` avec flash vert ; Erreur → retour au formulaire avec flash rouge

## Statut
✅ Terminé
