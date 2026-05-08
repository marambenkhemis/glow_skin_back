package com.glowskin.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Client")
public class Client extends Utilisateur{
    private String adresse;
    private String tel;


    @Override
    public String getRole() {
        return "CLIENT";
    }
}
