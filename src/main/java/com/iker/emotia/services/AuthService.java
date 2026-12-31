package com.iker.emotia.services;

import com.iker.emotia.dtos.authDtos.LoginResponse;
import com.iker.emotia.dtos.authDtos.RegisterUserRequest;
import com.iker.emotia.dtos.authDtos.LoginRequest;
import com.iker.emotia.entities.Role;
import com.iker.emotia.entities.User;
import com.iker.emotia.exceptions.PasswordsDontMatchException;
import com.iker.emotia.exceptions.UserAlreadyExistsException;
import com.iker.emotia.exceptions.UserDontExistsException;
import com.iker.emotia.repositories.AuthRespository;
import com.iker.emotia.security.JwtService;
import com.iker.emotia.security.SecurityUser;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

/**
 * Auth Service
 */
@Service
public class AuthService implements UserDetailsService {
    private final AuthRespository repository;
    private final JwtService jwtService;
    private final PasswordEncoder encoder;

    public AuthService(AuthRespository repository, JwtService jwtService, PasswordEncoder encoder) {
        this.repository = repository;
        this.jwtService = jwtService;
        this.encoder = encoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByUsername(username)
                .map(SecurityUser::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found!"));
    }

    public void createUser(RegisterUserRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email associated with another account");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole(Role.ROLE_USER);
        user.set_active(true); // Valor por defecto al crear una cuenta de empleado
        user.setAccount_created_at(LocalDate.now());
        repository.save(user);
    }

    public LoginResponse loginUser(LoginRequest request) {
        User user = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserDontExistsException("The user doesn't exists!"));

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new PasswordsDontMatchException("Incorrect Login!");
        }

        return new LoginResponse(
                jwtService.generateToken(user),
                user.getId_user(),
                user.getUsername(),
                user.getEmail(),
                user.getRole().toString()
        );
    }

    @Transactional
    public void updateAccountActiva(Long id, boolean isActive) {
        Optional<User> opUser = repository.findById(id);
        if (opUser.isPresent()) {
            User user = opUser.get();
            user.set_active(isActive);
            repository.save(user);
        }
    }

    @Transactional
    public void deleteAccount(Long id) {
        Optional<User> opUser = repository.findById(id);
        opUser.ifPresentOrElse(
                u -> repository.delete(u),
                () -> System.out.println("User not found!")
        );
    }
}
