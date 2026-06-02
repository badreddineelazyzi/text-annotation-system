# Issue 2 — Algorithme de Distribution Automatique

## Description
Implémenter la logique de distribution des textes entre les annotateurs.

## Règles
- Chaque texte est assigné à **au moins 3 annotateurs** (pour l'agrément inter-annotateurs)
- Pour N textes et K annotateurs, distribuer de manière équitable et aléatoire
- Exemple : 100 000 textes / 10 annotateurs → ~10 000 par annotateur, avec chevauchement

## Tâches
- [ ] Implémenter l'algorithme de distribution dans `DistributionService`
- [ ] Créer les `AnnotationTask` liant annotateurs et textes
- [ ] S'assurer que chaque texte a ≥3 annotateurs assignés
- [ ] Tester avec différentes configurations (peu/beaucoup d'annotateurs)
