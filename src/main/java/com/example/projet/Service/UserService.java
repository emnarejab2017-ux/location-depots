package com.example.projet.Service;

import com.example.projet.Dto.DtoUser;
import com.example.projet.Dto.LoginDto;
import com.example.projet.Models.StatutCompte;
import com.example.projet.Repository.UserRepository;
import com.example.projet.Models.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserRepository userRepository;
    public ResponseEntity<?> register(DtoUser dto){
        if (userRepository.existsByEmail(dto.getEmail())){
            return ResponseEntity.badRequest().body("Cet email est déjà utilisé.");
        }
        UserEntity newUser = new UserEntity();
        newUser.setNom(dto.getNom());
        newUser.setPrenom(dto.getPrenom());
        newUser.setEmail(dto.getEmail());
        newUser.setMdp(dto.getMdp()); // on va encoder plus tard
        newUser.setAdresse(dto.getAdresse());
        newUser.setTelephone(dto.getTelephone());
        newUser.setRole(dto.getRole());
        newUser.setMdp(passwordEncoder.encode(dto.getMdp()));

        newUser.setStatut(StatutCompte.EN_ATTENTE);
        userRepository.save(newUser);
        emailService.envoyerEmailAttenteValidation(newUser.getEmail(), newUser.getNom());
        return ResponseEntity.ok("Inscription réussie ");

    }
    public ResponseEntity<?> login(LoginDto dto) {
        Optional<UserEntity> userOpt = userRepository.findByEmail(dto.getEmail());

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email incorrect.");
        }

        UserEntity user = userOpt.get();

        if (!user.isActive()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Votre compte n'est pas encore activé.");
        }

        if (!passwordEncoder.matches(dto.getMdp(), user.getMdp())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Mot de passe incorrect.");
        }

        return ResponseEntity.ok("Connexion réussie !");
    }



}
