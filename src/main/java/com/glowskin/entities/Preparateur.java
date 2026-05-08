package com.glowskin.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PREPARATEUR")
public class Preparateur extends Utilisateur{

    @Override
    public String getRole() {
        return "PREPARATEUR";
    }
}
