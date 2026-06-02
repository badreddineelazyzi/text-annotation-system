# Issue 4 — Revue de Sécurité

## Description
Vérifier la sécurité de l'application.

## Points à vérifier
- Pas d'accès non autorisé aux pages admin
- Protection CSRF active
- Mots de passe correctement encodés (BCrypt)
- Prévention des injections SQL (requêtes paramétrées JPA)

## Tâches
- [ ] Tester l'accès aux URLs admin sans authentification
- [ ] Tester l'accès aux URLs admin avec un compte annotateur
- [ ] Vérifier l'encodage des mots de passe en base
- [ ] Vérifier la protection CSRF sur tous les formulaires
