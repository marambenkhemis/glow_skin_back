package com.glowskin.services;

import com.glowskin.entities.Commande;
import com.glowskin.enums.StatutCommande;

import java.util.List;

public interface ITraitementCommandeService {
    public List<Commande>  ConsulterCommandes(StatutCommande status);
    public void Livrer(int idCommande);
    public void CommencerPreparation(int idCommande);
    public void Confirmer(int idCommande,boolean choix);
}
