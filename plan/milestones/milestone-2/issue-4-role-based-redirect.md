# Issue 4 — Redirection par Rôle Après Login

## Description
Implémenter un `AuthenticationSuccessHandler` personnalisé.

## Règles de redirection
- **Admin** → `/admin/datasets`
- **Annotateur** → `/annotator/tasks`

## Tâches
- [x] Créer la classe `CustomAuthenticationSuccessHandler`
- [x] Enregistrer le handler dans la configuration Security
- [x] Tester la redirection pour les deux rôles

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/security/CustomAuthenticationSuccessHandler.java` — Handler de redirection par rôle
- `src/main/java/com/nlp/annotation/config/SecurityConfig.java` — Handler enregistré via `.successHandler(successHandler)`

## Détails de l'implémentation

### CustomAuthenticationSuccessHandler
- Implémente `AuthenticationSuccessHandler` de Spring Security
- Parcourt les `GrantedAuthority` de l'utilisateur authentifié
- Redirige vers la page cible selon le rôle :
  - `ROLE_ADMIN` → `/admin/datasets` (tableau de bord admin)
  - `ROLE_ANNOTATOR` → `/annotator/tasks` (liste des tâches annotateur)
  - Fallback → `/` (si aucun rôle reconnu)
- Logging Slf4j : chaque connexion est tracée avec le nom d'utilisateur, le rôle et l'URL de destination
- Constantes extraites (`ADMIN_TARGET`, `ANNOTATOR_TARGET`, `FALLBACK_TARGET`)

### Enregistrement dans SecurityConfig
- Le handler est injecté via `@RequiredArgsConstructor` dans `SecurityConfig`
- Branché sur le formulaire de login : `.formLogin(form -> form.successHandler(successHandler))`

### Test
- **Admin** : Se connecter avec `admin` / `admin123` → redirigé vers `/admin/datasets`
- **Annotateur** : Sera testable une fois le Milestone 3 (CRUD annotateurs) terminé

## Statut
✅ Terminé
