# Issue 4 — Interface d'Annotation

## Description
Créer `/annotator/tasks/{datasetId}/annotate` — la page principale d'annotation.

## Éléments de l'interface
- Affichage du texte courant (ou paire : Text1, Text2)
- Boutons/radio pour les classes possibles (ex: `similar` / `not similar`)
- Navigation : Précédent / Suivant
- Indicateur de progression (ex: "Texte 23 / 500")
- Bouton de sauvegarde (auto ou manuel)

## Tâches
- [ ] Créer le template `annotator/annotate.html`
- [ ] Implémenter la navigation entre les textes
- [ ] Afficher les classes dynamiquement selon le dataset
- [ ] Pré-sélectionner la classe si déjà annotée
- [ ] Implémenter l'indicateur de progression
