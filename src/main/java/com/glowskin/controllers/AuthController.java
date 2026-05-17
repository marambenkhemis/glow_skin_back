package com.glowskin.controllers;

import com.glowskin.dto.LoginRequest;
import com.glowskin.entities.Client;
import com.glowskin.entities.Utilisateur;
import com.glowskin.services.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(
        origins = "http://localhost:4200",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
                RequestMethod.PATCH, RequestMethod.DELETE, RequestMethod.OPTIONS}
)
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    private IAuthService authService;

    @PostMapping("/login")
    public Utilisateur login(@RequestBody LoginRequest req){
        return authService.login(req);
    }

    @PostMapping("/register")
    public Client sInscrire(@RequestBody Client client){
        return authService.sInscrire(client);
    }
}
