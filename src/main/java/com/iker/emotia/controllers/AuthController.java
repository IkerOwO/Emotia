package com.iker.emotia.controllers;

import com.iker.therapyhiabackend.dtos.authDtos.LoginRequest;
import com.iker.therapyhiabackend.dtos.authDtos.LoginResponse;
import com.iker.therapyhiabackend.dtos.authDtos.RegisterUserRequest;
import com.iker.therapyhiabackend.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<?> createUser(@Valid @RequestBody RegisterUserRequest request) {
        service.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(service.loginUser(request));
    }

    @PutMapping("/{id}/cuentaActiva")
    public ResponseEntity<?> updateAccountActiva(@Valid @RequestBody boolean cuentaActiva, @PathVariable Long id) {
        service.updateAccountActiva(id, cuentaActiva);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
