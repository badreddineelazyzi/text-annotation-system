package com.nlp.annotation.service;

import com.nlp.annotation.domain.dto.AnnotatorDto;
import com.nlp.annotation.domain.entity.User;
import com.nlp.annotation.domain.enums.Role;
import com.nlp.annotation.repository.AnnotationTaskRepository;
import com.nlp.annotation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for annotator-specific operations exposed to Admin controllers.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AnnotatorService {

    private final UserRepository userRepository;
    private final AnnotationTaskRepository annotationTaskRepository;

    /**
     * Returns every annotator account enriched with their assigned task count.
     */
    @Transactional(readOnly = true)
    public List<AnnotatorDto> getAnnotatorsList() {
        log.info("Fetching all annotator accounts and their task counts");
        List<User> annotators = userRepository.findAllByRole(Role.ANNOTATOR);
        return annotators.stream()
                .map(user -> new AnnotatorDto(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getCreatedAt(),
                        annotationTaskRepository.countByAnnotatorId(user.getId())
                ))
                .collect(Collectors.toList());
    }
}
