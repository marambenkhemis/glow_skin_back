package com.glowskin.services;

import com.glowskin.dto.CommandeRequest;
import com.glowskin.entities.Commande;
import com.glowskin.entities.LigneCommande;
import com.glowskin.enums.StatutCommande;

import java.util.List;

public interface ICommandeService {
    public Commande CreerCommande(CommandeRequest req);
    public Commande ValiderCommande(Integer idCommande);
    public Commande AnnulerCommande(Integer idCommande);
    public Commande CommencerPreparation(Integer idCommande);
    public Commande marquerPrete(Integer idCommande);
    public Commande confirmerLivraison(Integer commandeId,boolean confirme);
    public Commande demarrerLivraison(Integer commandeId);
    public Commande assignerLivreur(Integer commandeId,Integer livreurId);
    public Commande assignerPreparateur(Integer commandeId,Integer preparateurId);
    public Commande refuserCommande(Integer commandeId);
    public List<Commande> getAll();
    public List<Commande> getByClient(Integer clientId);
    public List<Commande> getByLivreur(Integer livreurId);
    public List<Commande> getByPreparateur(Integer preparateurId);
    public List<Commande> getByStatut(StatutCommande statutCommande);
    public Commande getById(Integer id);
}
