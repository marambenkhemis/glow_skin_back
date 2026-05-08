package com.glowskin.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@DiscriminatorValue("PREPARATEUR")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Preparateur extends Utilisateur{
@OneToMany
private List<Commande> commandes;
    @Override
    public String getRole() {
        return "PREPARATEUR";
    }
}
