package com.minimarket.service;

import com.minimarket.model.AppUser;
import com.minimarket.model.Role;
import com.minimarket.repository.UserRepository;
import com.minimarket.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    private final PasswordEncoder passwordEncoder; // Injecter l'encodeur
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    public AppUser register(AppUser user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email déjà utilisé");
        }
        // CRYPTAGE DU MOT DE PASSE ICI
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if (user.getRole() == null) user.setRole(Role.CLIENT);
        return userRepository.save(user);
    }

    // NOUVELLE MÉTHODE DE LOGIN
    public String login(String email, String password) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );
        // Si on arrive ici, c'est que le mot de passe est bon
        return jwtUtils.generateToken(email);
    }



    public List<AppUser> getAllUsers() {
        return userRepository.findAll();
    }

    public AppUser getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
    }
}