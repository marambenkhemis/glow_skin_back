package com.glowskin.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Administrateur extends Utilisateur {
    @OneToMany
    private List<Produit> produits;

    @Override
    public String getRole() {
        return "Administrateur";
    }

}
