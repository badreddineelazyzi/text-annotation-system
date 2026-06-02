# Issue 1 — Affectation des Annotateurs à un Dataset

## Description
Créer la page `/admin/datasets/{id}/assign` pour affecter des annotateurs.

## Interface
- Liste de checkboxes avec tous les annotateurs disponibles
- L'admin coche les annotateurs souhaités et valide
- L'affectation déclenche la distribution automatique des textes

## Tâches
- [ ] Créer le template `datasets/assign.html`
- [ ] Implémenter l'endpoint d'affectation
- [ ] Appeler l'algorithme de distribution après validation
