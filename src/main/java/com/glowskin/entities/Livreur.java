package com.glowskin.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Entity
@DiscriminatorValue("LIVREUR")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Livreur extends Utilisateur{
    private String vehicule;
    private boolean disponibilite;
@OneToMany
private List<Commande> commandes;

    @Override
    public String getRole() {
        return "LIVREUR";
    }
}
