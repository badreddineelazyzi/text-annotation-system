# Issue 2 — Parser CSV/JSON

## Description
Implémenter un service pour parser les fichiers uploadés et persister les données.

## Formats supportés
- **CSV** : colonnes `id`, `text` (texte simple) ou `id`, `text1`, `text2` (paire de textes)
- **JSON** : tableau d'objets avec les mêmes champs

## Tâches
- [ ] Créer `DatasetParserService`
- [ ] Implémenter le parsing CSV
- [ ] Implémenter le parsing JSON
- [ ] Détecter automatiquement le format (simple vs paire)
- [ ] Persister les lignes en tant qu'entités `TextPair`
- [ ] Gérer les erreurs de parsing (fichier invalide, colonnes manquantes)
