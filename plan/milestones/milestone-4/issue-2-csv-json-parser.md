# Issue 2 — Parser CSV/JSON

## Description
Implémenter un service pour parser les fichiers uploadés et persister les données.

## Formats supportés
- **CSV** : colonnes `id`, `text` (texte simple) ou `id`, `text1`, `text2` (paire de textes)
- **JSON** : tableau d'objets avec les mêmes champs

## Tâches
- [x] Créer `DatasetParserService`
- [x] Implémenter le parsing CSV
- [x] Implémenter le parsing JSON
- [x] Détecter automatiquement le format (simple vs paire)
- [x] Persister les lignes en tant qu'entités `TextPair`
- [x] Gérer les erreurs de parsing (fichier invalide, colonnes manquantes)

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/service/DatasetParserService.java` — Service de parsing CSV/JSON avec détection automatique
- `src/main/java/com/nlp/annotation/service/DatasetService.java` — Intégration du parser dans le flux de création

## Détails de l'implémentation

### DatasetParserService
- **CSV** : Lecture ligne par ligne avec `BufferedReader`, splitter personnalisé gérant les champs entre guillemets (virgules dans les textes)
- **JSON** : Parsing via Jackson `ObjectMapper` en `List<Map<String, Object>>`
- **Auto-détection** :
  - CSV : cherche les colonnes `text1`+`text2` (paire) ou `text` (simple) dans le header
  - JSON : vérifie la présence des clés `text1`/`text2` ou `text` dans le premier objet
- **Persistance** : `TextPair` entities sauvegardées en batch via `saveAll()`
- **Erreurs** : Messages clairs pour fichier vide, colonnes manquantes, JSON invalide, aucune donnée

### Intégration dans DatasetService
- Après le `save()` du Dataset, le fichier stocké est rouvert en `InputStream` et passé au `DatasetParserService.parseAndPersist()`
- Le parsing est dans la même transaction : si le parsing échoue, le dataset et le fichier ne sont pas conservés

## Statut
✅ Terminé
