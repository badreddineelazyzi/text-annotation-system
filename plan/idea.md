# Idée du Projet

Plateforme intelligente d'annotation collaborative et d'apprentissage supervisé en traitement automatique du langage naturel (NLP).

## Contexte
Application web permettant l'annotation manuelle de données textuelles pour la classification de texte en NLP. Les annotations collectées seront utilisées pour entraîner et évaluer des modèles Deep Learning de classification supervisée.

## Stack Technique
- **Backend** : Spring Boot
- **Frontend** : Thymeleaf
- **Base de données** : MariaDB / MySQL
- **Sécurité** : Spring Security
- **NLP** : Python (train.py, test.py)

## Rôles
- **Administrateur** : Gestion des datasets, annotateurs, suivi, export, entraînement NLP
- **Annotateur** : Annotation de textes, navigation, statistiques personnelles

## Types de tâches d'annotation
- Similarité textuelle (similar / not similar)
- Inférence textuelle — NLI (entails / contradiction / neutral)
- Analyse de sentiment (positive / négative)
- Chaque texte annoté par ≥3 annotateurs pour mesurer l'agrément (Kappa)
