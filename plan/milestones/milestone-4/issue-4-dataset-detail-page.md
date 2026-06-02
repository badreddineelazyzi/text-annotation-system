# Issue 4 — Page de Détails d'un Dataset

## Description
Créer la page `/admin/datasets/{id}` montrant les informations complètes d'un dataset.

## Sections
- Métadonnées (nom, description, classes)
- Tableau des textes/paires de textes contenus
- Liste des annotateurs assignés avec statistiques de progression
- Bouton pour désaffecter un annotateur (**sans supprimer ses annotations existantes**)

## Tâches
- [ ] Créer le template `datasets/detail.html`
- [ ] Afficher les métadonnées du dataset
- [ ] Paginer le tableau des textes
- [ ] Afficher la progression par annotateur
- [ ] Implémenter la désaffectation d'annotateur
