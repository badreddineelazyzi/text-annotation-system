# Issue 1 — Algorithme de Détection des Spammeurs

## Description
Implémenter la détection automatique des annotateurs qui annotent aléatoirement.

## Critères de détection
- Distribution uniforme/aléatoire des classes (entropie élevée)
- Très faible agrément avec les autres annotateurs (Kappa outliers)
- Temps d'annotation anormalement court

## Tâches
- [ ] Implémenter l'algorithme de détection dans `SpammerDetectionService`
- [ ] Calculer les scores de suspicion pour chaque annotateur
- [ ] Afficher les annotateurs suspects sur le dashboard admin
- [ ] Permettre à l'admin de confirmer/ignorer les alertes
