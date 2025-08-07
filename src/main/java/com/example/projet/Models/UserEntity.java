package com.example.projet.Models;

import jakarta.persistence.*;
import lombok.*;

@Inheritance(strategy = InheritanceType.JOINED)
@Entity
@Table(name="client")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id_u;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private Integer telephone;

    @Column(nullable = false)
    private String mdp;

    private String adresse;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private StatutCompte statut; // EN_ATTENTE, VALIDE, REJETE

    public enum Role {
        ADMIN,
        CLIENT
    }
    @Column(nullable = false)
    private boolean active = false;
}
