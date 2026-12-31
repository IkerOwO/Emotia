package com.iker.emotia.services;

import com.iker.emotia.dtos.authDtos.LoginRequest;
import com.iker.emotia.dtos.authDtos.LoginResponse;
import com.iker.emotia.dtos.authDtos.RegisterTherapistRequest;
import com.iker.emotia.entities.Role;
import com.iker.emotia.entities.Therapist;
import com.iker.emotia.exceptions.PasswordsDontMatchException;
import com.iker.emotia.exceptions.UserAlreadyExistsException;
import com.iker.emotia.exceptions.UserDontExistsException;
import com.iker.emotia.repositories.TherapistRepository;
import com.iker.emotia.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class TherapistService {
    private final TherapistRepository repository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public TherapistService(TherapistRepository repository, JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    public String getTherapistEmailById(Long id) {
        String email = "";
        Optional<Therapist> opTherapist = repository.getEmailById(id);
        if (opTherapist.isPresent()) {
            Therapist therapist = opTherapist.get();
            email = therapist.getEmail();
        }
        return email;
    }

    public void createTherapistUser(RegisterTherapistRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email associated with another account!");
        }
        Therapist therapist = new Therapist();
        therapist.setName(request.getName());
        therapist.setEmail(request.getEmail());
        therapist.setPassword(passwordEncoder.encode(request.getPassword()));
        therapist.setRole(Role.ROLE_THERAPIST);
        therapist.set_account_active(true);
        therapist.setAccount_created_at(LocalDate.now());
        repository.save(therapist);
    }

    public LoginResponse loginTherapist(LoginRequest request) {
        Therapist therapist = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserDontExistsException("The provided user doesn't exists!"));

        if (!passwordEncoder.matches(request.getPassword(), therapist.getPassword())) {
            throw new PasswordsDontMatchException("Incorrect Login!");
        }

        return new LoginResponse(
                jwtService.generateTherapistToken(therapist),
                therapist.getId_therapist(),
                therapist.getUsername(),
                therapist.getEmail(),
                therapist.getRole().toString()
        );
    }

    @Transactional
    public void updateAccountActive(Long id, boolean isActive) {
        Optional<Therapist> opTherapist = repository.findById(id);
        if (opTherapist.isPresent()) {
            Therapist therapist = opTherapist.get();
            therapist.set_account_active(isActive);
            repository.save(therapist);
        }
    }

    @Transactional
    public void deleteAccount(Long id) {
        Optional<Therapist> opTherapist = repository.findById(id);
        opTherapist.ifPresentOrElse(
                t -> repository.delete(t),
                () -> System.out.println("User not found!")
        );
    }
}

