package com.minimarket.controller;

import com.minimarket.dto.ApiResponse;
import com.minimarket.dto.LoginRequestDto;
import com.minimarket.model.AppUser;
import com.minimarket.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequestDto request) {
        String token = userService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(ApiResponse.success(token, "Authentification réussie"));
    }

    // Inscription (Register)
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AppUser>> register(@RequestBody AppUser user) {
        return ResponseEntity.ok(ApiResponse.success(userService.register(user), "Utilisateur créé avec succès"));
    }

    // Lister les utilisateurs (Pour l'Admin)
    @GetMapping
    public ResponseEntity<ApiResponse<List<AppUser>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(userService.getAllUsers(), "Liste des utilisateurs"));
    }
}