package com.example.projet.Controller;

import com.example.projet.Dto.DtoUser;
import com.example.projet.Dto.LoginDto;
import com.example.projet.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserCotroller {
    @Autowired
    private UserService userService;

    @PostMapping("/register") // URL complète : /api/user/register
    public ResponseEntity<?> registerUser(@RequestBody DtoUser dto) {
        return userService.register(dto);
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto dto) {
        return userService.login(dto);
    }
}

