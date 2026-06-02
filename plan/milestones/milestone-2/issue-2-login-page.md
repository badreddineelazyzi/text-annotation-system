# Issue 2 — Page de Login (Thymeleaf)

## Description
Créer une page de connexion stylisée avec Thymeleaf.

## Tâches
- [x] Créer `login.html` avec champs username/password
- [x] Afficher les messages d'erreur en cas d'échec
- [x] Ajouter le branding/logo de l'application
- [x] Styliser avec CSS

## Fichiers créés / modifiés
- `src/main/resources/templates/login.html` — Template Thymeleaf complet
- `src/main/resources/static/css/login.css` — Feuille de style dédiée

## Détails de l'implémentation
- **Logo** : Icône SVG NLP (document avec texte) dans un anneau dégradé pulsant
- **Branding** : Titre « NLP Annotate » en dégradé, sous-titre « Collaborative Text Annotation Platform »
- **Formulaire** : Champs username/password avec icônes SVG intégrées, case « Remember me »
- **Messages d'alerte** : Erreur (rouge), déconnexion réussie (vert), accès refusé (orange)
- **Animations** : Orbes flottantes en arrière-plan, particules montantes, carte glassmorphism avec apparition animée, spinner de chargement au submit
- **CSS externalisé** : Toute la mise en forme dans `/css/login.css` (séparation des responsabilités)
- **Responsive** : Adapté aux écrans mobiles (< 480px)

## Statut
✅ Terminé
