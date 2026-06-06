package com.nlp.annotation.service;

import com.nlp.annotation.domain.entity.User;
import com.nlp.annotation.domain.enums.Role;
import com.nlp.annotation.repository.AnnotationRepository;
import com.nlp.annotation.repository.AnnotationTaskRepository;
import com.nlp.annotation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for User management.
 * <p>
 * All password handling goes through this service so that
 * BCrypt encoding is applied consistently — no raw passwords
 * should ever be persisted to the database.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AnnotationTaskRepository annotationTaskRepository;
    private final AnnotationRepository annotationRepository;

    // ──────────────────────────────────────────────
    //  CREATE
    // ──────────────────────────────────────────────

    /**
     * Creates a new annotator account with an encoded password.
     *
     * @param username plain-text username (must be unique)
     * @param rawPassword plain-text password — will be BCrypt-encoded before storage
     * @param email e-mail address (must be unique)
     * @return the persisted User entity
     * @throws IllegalArgumentException if username or email already exist
     */
    @Transactional
    public User createAnnotator(String username, String rawPassword, String email) {
        validateUniqueness(username, email);

        User annotator = User.builder()
                .username(username.trim())
                .password(passwordEncoder.encode(rawPassword))
                .email(email.trim().toLowerCase())
                .role(Role.ANNOTATOR)
                .build();

        User saved = userRepository.save(annotator);
        log.info("Created annotator '{}' (id={})", saved.getUsername(), saved.getId());
        return saved;
    }

    // ──────────────────────────────────────────────
    //  READ
    // ──────────────────────────────────────────────

    public List<User> findAllAnnotators() {
        return userRepository.findAllByRole(Role.ANNOTATOR);
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // ──────────────────────────────────────────────
    //  UPDATE
    // ──────────────────────────────────────────────

    /**
     * Updates an existing annotator's profile.
     * If {@code newRawPassword} is null or blank the password is left unchanged.
     *
     * @param id the user ID
     * @param username new username
     * @param email new email
     * @param newRawPassword new plain-text password (nullable — skip if blank)
     * @return the updated User entity
     * @throws IllegalArgumentException if the user is not found or uniqueness violated
     */
    @Transactional
    public User updateAnnotator(Long id, String username, String email, String newRawPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));

        // Check uniqueness only if values changed
        if (!user.getUsername().equals(username.trim()) && userRepository.existsByUsername(username.trim())) {
            throw new IllegalArgumentException("Username '" + username + "' is already taken");
        }
        if (!user.getEmail().equalsIgnoreCase(email.trim()) && userRepository.existsByEmail(email.trim().toLowerCase())) {
            throw new IllegalArgumentException("Email '" + email + "' is already in use");
        }

        user.setUsername(username.trim());
        user.setEmail(email.trim().toLowerCase());

        if (newRawPassword != null && !newRawPassword.isBlank()) {
            user.setPassword(passwordEncoder.encode(newRawPassword));
            log.info("Password updated for user '{}' (id={})", user.getUsername(), id);
        }

        User updated = userRepository.save(user);
        log.info("Updated annotator '{}' (id={})", updated.getUsername(), updated.getId());
        return updated;
    }

    // ──────────────────────────────────────────────
    //  DELETE
    // ──────────────────────────────────────────────

    @Transactional
    public void deleteAnnotator(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));

        // Nullify FK references to preserve annotations and tasks
        annotationRepository.nullifyAnnotatorByAnnotatorId(id);
        annotationTaskRepository.nullifyAnnotatorByAnnotatorId(id);
        log.info("Nullified annotation/task references for annotator '{}' (id={})", user.getUsername(), id);

        userRepository.delete(user);
        log.info("Deleted annotator '{}' (id={})", user.getUsername(), id);
    }

    // ──────────────────────────────────────────────
    //  PASSWORD UTILITIES
    // ──────────────────────────────────────────────

    /**
     * Encodes a raw password using the configured PasswordEncoder (BCrypt).
     * Useful for any ad-hoc password encoding needs.
     */
    public String encodePassword(String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }

    /**
     * Verifies a raw password against an encoded hash.
     */
    public boolean matchesPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    // ──────────────────────────────────────────────
    //  PRIVATE HELPERS
    // ──────────────────────────────────────────────

    private void validateUniqueness(String username, String email) {
        if (userRepository.existsByUsername(username.trim())) {
            throw new IllegalArgumentException("Username '" + username + "' is already taken");
        }
        if (userRepository.existsByEmail(email.trim().toLowerCase())) {
            throw new IllegalArgumentException("Email '" + email + "' is already in use");
        }
    }
}
