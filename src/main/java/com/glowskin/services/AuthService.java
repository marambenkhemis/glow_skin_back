package com.glowskin.services;

import com.glowskin.dto.LoginRequest;
import com.glowskin.entities.Client;
import com.glowskin.entities.Utilisateur;
import com.glowskin.repositories.ClientRepo;
import com.glowskin.repositories.UtilisateurRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService implements IAuthService{

    @Autowired
    private UtilisateurRepo utilisateurRepo;
    @Autowired
    private ClientRepo clientRepo;

    @Override
    public Utilisateur login(LoginRequest req) {
        Utilisateur u=utilisateurRepo.findByEmail(req.getEmail())
                .orElseThrow(()->new RuntimeException("Utilisateur non trouvé"));
        if(!u.getPassword().equals(req.getPassword())) throw new RuntimeException("Mot de passe incorrect");

        return u;
    }

    @Override
    public Client sInscrire(Client client) {
        if(utilisateurRepo.findByEmail(client.getEmail()).isPresent())
            throw new RuntimeException("Email déjà utilisé");
        client.setActif(true);
        return clientRepo.save(client);
    }
}
