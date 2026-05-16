package com.glowskin.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "lignes_commande")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class LigneCommande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private int quantite;

    @ManyToOne
    @JoinColumn(name = "commande_id")
    @JsonIgnoreProperties({"lignes", "client", "preparateur", "livreur"})
    private Commande commande;
    @ManyToOne
    @JoinColumn(name = "id_produit")
    @JsonIgnoreProperties({"ligneCommandes"})
    private Produit produit;

    public double calculTotal(){
        return quantite*produit.getPrix();
    }
}
