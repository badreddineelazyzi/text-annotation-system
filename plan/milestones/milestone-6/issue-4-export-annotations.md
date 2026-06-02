# Issue 4 — Export des Annotations (CSV/JSON)

## Description
Créer un endpoint `/admin/datasets/{id}/export` pour télécharger les annotations.

## Format de sortie
- **CSV** ou **JSON** (sélectionnable)
- Colonnes : `id`, `text` (ou `text1`, `text2`), `class`, `annotator`, `annotation_date`

## Tâches
- [ ] Implémenter l'export CSV
- [ ] Implémenter l'export JSON
- [ ] Ajouter un bouton de téléchargement sur la page du dataset
- [ ] Gérer les grands fichiers (streaming)
