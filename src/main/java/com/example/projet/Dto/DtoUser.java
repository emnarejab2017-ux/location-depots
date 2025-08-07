package com.example.projet.Dto;

import com.example.projet.Models.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoUser {
    private String nom;
    private String prenom;
    private String adresse;
    private Integer telephone;
    private String email;
    private String mdp;
    private UserEntity.Role role;
}
