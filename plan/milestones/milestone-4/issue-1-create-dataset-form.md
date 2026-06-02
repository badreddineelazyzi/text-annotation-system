# Issue 1 — Formulaire de Création de Dataset

## Description
Créer la page `/admin/datasets/create` permettant d'importer un dataset.

## Champs du formulaire
- Nom du dataset
- Upload de fichier (CSV ou JSON)
- Liste des classes possibles séparées par `;` (ex: `similar;not similar`)
- Description (optionnelle)

## Tâches
- [ ] Créer le template `datasets/create.html`
- [ ] Implémenter le contrôleur `DatasetController`
- [ ] Gérer l'upload de fichier (multipart)
- [ ] Valider les champs du formulaire
- [ ] Stocker le fichier et créer l'entité Dataset
