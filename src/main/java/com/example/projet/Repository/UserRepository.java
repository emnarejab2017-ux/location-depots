package com.example.projet.Repository;

import com.example.projet.Models.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    // Pour chercher un utilisateur par email
    Optional<UserEntity> findByEmail(String email);

    // Pour vérifier si un email existe déjà
    boolean existsByEmail(String email);
}

