# Issue 2 — Ajout d'un Annotateur

## Description
Créer un formulaire `/admin/annotators/add` pour ajouter un nouvel annotateur.

## Champs du formulaire
- Username
- Email
- Mot de passe

## Tâches
- [ ] Créer le template `annotators/add.html`
- [ ] Implémenter l'endpoint POST de création
- [ ] Encoder le mot de passe avec BCrypt
- [ ] Assigner automatiquement le rôle `ANNOTATOR_ROLE`
- [ ] Validation des champs (username unique, email valide)
