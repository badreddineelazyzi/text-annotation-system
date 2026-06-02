package com.nlp.annotation.repository;

import com.nlp.annotation.domain.entity.User;
import com.nlp.annotation.domain.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByRole(Role role);
}
