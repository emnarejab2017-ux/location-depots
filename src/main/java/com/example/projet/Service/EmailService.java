package com.example.projet.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service

public class EmailService {
    @Autowired
    private JavaMailSender mailSender;
    public void envoyerEmailAttenteValidation(String to, String nom) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Votre inscription est en attente");
        message.setText("Bonjour " + nom + ",\n\nVotre compte a été créé, mais vous devez attendre que l'administrateur le valide.");

        mailSender.send(message);
    }
}
