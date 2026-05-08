package com.glowskin.entities;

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
    private Commande commande;
    @ManyToOne
    @JoinColumn(name = "id_produit")
    private Produit produit;

    /*@ManyToOne
    @JoinColumn(name = "produit_id")
    private Produit produit;

    public double calculTotal(){
        return quantite*produit.getPrix();
    }*/
}
