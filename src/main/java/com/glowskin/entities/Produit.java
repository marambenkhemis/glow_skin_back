package com.glowskin.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "produit")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    @Column(columnDefinition = "TEXT")
    private String description;
    private double prix;
    private Integer stock;
    private double promotion = 0;
    private double tauxReduction = 0;
    @Column(columnDefinition = "TEXT")
    private String imageUrl;
    private double note = 0;
    private int nombreAvis = 0;

    @ManyToOne
    @JoinColumn(name = "id_administrateur")
    @JsonIgnoreProperties({"password","produits"})
    private Administrateur administrateur;
    @ManyToOne
    @JoinColumn(name = "id_categorie")
    @JsonIgnoreProperties({"produits"})
    private  Categorie categorie;
    @OneToMany(mappedBy = "produit")
    @JsonIgnoreProperties({"produit", "commande"})
    private List<LigneCommande> ligneCommandes;
}
