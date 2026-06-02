# Issue 3 — Encodage des Mots de Passe

## Description
Utiliser `BCryptPasswordEncoder` pour tous les mots de passe stockés.

## Tâches
- [x] Configurer le bean `BCryptPasswordEncoder`
- [x] S'assurer que le compte admin seedé utilise un mot de passe encodé
- [x] Encoder les mots de passe lors de la création d'annotateurs

## Fichiers créés / modifiés
- `src/main/java/com/nlp/annotation/config/SecurityConfig.java` — Bean `BCryptPasswordEncoder` (déjà en place depuis M2-I1)
- `src/main/java/com/nlp/annotation/bootstrap/AdminSeeder.java` — `passwordEncoder.encode()` sur le mot de passe admin (déjà en place depuis M1)
- `src/main/java/com/nlp/annotation/service/UserService.java` — **[NOUVEAU]** Service centralisé pour la gestion des utilisateurs
- `src/main/java/com/nlp/annotation/repository/UserRepository.java` — Ajout de `existsByUsername()`, `existsByEmail()`, `findAllByRole()`

## Détails de l'implémentation

### Bean BCryptPasswordEncoder
Configuré dans `SecurityConfig` en tant que `@Bean PasswordEncoder`.
Injecté automatiquement partout via `@RequiredArgsConstructor`.

### AdminSeeder
Utilise `passwordEncoder.encode(adminPassword)` à la ligne 41 — le mot de passe est **toujours encodé en BCrypt** avant d'être sauvegardé en base.

### UserService (nouveau)
Point d'entrée unique pour toute opération CRUD sur les utilisateurs :
- `createAnnotator(username, rawPassword, email)` — encode le mot de passe en BCrypt avant la persistance
- `updateAnnotator(id, username, email, newRawPassword)` — ré-encode si un nouveau mot de passe est fourni
- `encodePassword(raw)` / `matchesPassword(raw, encoded)` — utilitaires de mot de passe
- Validation d'unicité (username + email) intégrée
- Logging de toutes les opérations sensibles

### Garantie
Aucun mot de passe en clair ne peut être persisté en base de données : toutes les créations et mises à jour passent obligatoirement par le `PasswordEncoder`.

## Statut
✅ Terminé
