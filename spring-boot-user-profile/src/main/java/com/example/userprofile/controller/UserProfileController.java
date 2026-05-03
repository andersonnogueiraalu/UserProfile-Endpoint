package com.example.userprofile.controller;

import com.example.userprofile.model.UserProfile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UserProfileController {

    private final Map<Long, UserProfile> usuarios = new HashMap<>();

    public UserProfileController() {
        usuarios.put(1L, new UserProfile(1L, "Maria Silva", "maria.silva@email.com", "123.456.789-00"));
        usuarios.put(2L, new UserProfile(2L, "João Santos", "joao.santos@email.com", "987.654.321-00"));
    }

    @GetMapping("/{id}/perfil")
    public ResponseEntity<UserProfile> getPerfil(@PathVariable Long id) {
        UserProfile usuario = usuarios.get(id);

        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario);
    }
}
