# Issue 4 — Redirection par Rôle Après Login

## Description
Implémenter un `AuthenticationSuccessHandler` personnalisé.

## Règles de redirection
- **Admin** → `/admin/datasets`
- **Annotateur** → `/annotator/tasks`

## Tâches
- [ ] Créer la classe `CustomAuthenticationSuccessHandler`
- [ ] Enregistrer le handler dans la configuration Security
- [ ] Tester la redirection pour les deux rôles
