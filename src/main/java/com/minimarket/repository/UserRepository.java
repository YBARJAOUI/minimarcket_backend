package com.minimarket.repository;

import com.minimarket.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<AppUser, Long> {
    // Méthode magique pour trouver par email
    Optional<AppUser> findByEmail(String email);

    // Vérifier si un email existe déjà (pour l'inscription)
    Boolean existsByEmail(String email);
}