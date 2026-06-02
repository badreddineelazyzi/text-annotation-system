# Issue 2 — Intégration du Script d'Entraînement NLP (Backend)

## Description
Créer un service pour exécuter des scripts Python depuis Spring Boot.

## Détails techniques
- Appeler `train.py` via `ProcessBuilder` ou un service REST intermédiaire
- Passer les données annotées exportées en entrée
- Capturer les logs stdout/stderr

## Tâches
- [ ] Créer `PythonExecutionService`
- [ ] Implémenter l'exécution de `train.py` via `ProcessBuilder`
- [ ] Passer les paramètres (chemin des données, hyperparamètres)
- [ ] Capturer et stocker les logs en temps réel
- [ ] Gérer les erreurs d'exécution
