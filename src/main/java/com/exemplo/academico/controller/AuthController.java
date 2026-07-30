package com.exemplo.academico.controller;

import com.exemplo.academico.dto.*;
import com.exemplo.academico.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service) { this.service = service; }
    @PostMapping("/login") public LoginResponse login(@Valid @RequestBody LoginRequest request) { return service.login(request); }
    @GetMapping("/me") public UsuarioAuthDto me(Authentication authentication) { return service.atual(authentication.getName()); }
}
