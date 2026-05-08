package com.glowskin.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.glowskin.enums.StatutCommande;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "commandes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String reference;
    private LocalDateTime dateCommande;
    private double montantTotal;

    @Enumerated(EnumType.STRING)
    private StatutCommande statutCommande;

    private String adresseLivraison;
    private String modePaiement;

    @ManyToOne
    @JoinColumn(name = "client_id")
    @JsonIgnoreProperties({"password","commandes"})
    private Client client;

    @ManyToOne
    @JoinColumn(name = "preparateur_id")
    @JsonIgnoreProperties({"password","commandes"})
    private Preparateur preparateur;

    /*
    @ManyToOne
    @JoinColumn(name = "livreur_id")
    @JsonIgnoreProperties({"password","commandes"})
    private Livreur livreur;
     */

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonIgnoreProperties("commande")
    private List<LigneCommande> lignes;

    private LocalDateTime dateLivraison;

}
