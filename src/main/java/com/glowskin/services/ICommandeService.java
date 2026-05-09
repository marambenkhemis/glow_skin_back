package com.glowskin.services;

import com.glowskin.entities.Commande;

public interface ICommandeService {
    public void CreerComande(Commande commande);
    public void ValiderCommande(int idCommande);
    public void AnnulerCommande(int idCommande);
    public double CalculerTotal(int idCommande);
    public void MettreAJourStock(int idCommande);
}
