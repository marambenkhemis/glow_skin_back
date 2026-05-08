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
    private String description;
    private Double prix;
    private Integer stock;
    private Double promotion;
    private Double tauxReduction;
    @ManyToOne
    @JoinColumn(name = "id_administrateur")
    @JsonIgnoreProperties({"password","produits"})
    private Administrateur administrateur;
    @ManyToOne
    @JoinColumn(name = "id_categorie")
    @JsonIgnoreProperties({"produits"})
    private  Categorie categorie;
    @OneToMany(mappedBy = "produit")
    private List<LigneCommande> ligneCommandes;
}
