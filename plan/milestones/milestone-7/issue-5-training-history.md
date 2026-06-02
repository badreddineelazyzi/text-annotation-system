# Issue 5 — Historique et Résultats des Entraînements

## Description
Créer la page `/admin/training/history` pour consulter l'historique.

## Informations affichées
- Tableau des entraînements passés (date, paramètres, scores)
- Drill-down vers les logs complets, accuracy, F1-score
- Optionnel : graphiques de tendances des métriques

## Tâches
- [ ] Créer le template `admin/training/history.html`
- [ ] Lister les `TrainingRun` par date décroissante
- [ ] Afficher les détails d'un entraînement
- [ ] Optionnel : graphiques avec Chart.js
