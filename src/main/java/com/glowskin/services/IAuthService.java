package com.glowskin.services;

import com.glowskin.dto.LoginRequest;
import com.glowskin.entities.Client;
import com.glowskin.entities.Utilisateur;

public interface IAuthService {
    public Utilisateur login(LoginRequest req);
    public Client sInscrire(Client client);
}
