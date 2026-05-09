package com.glowskin.services;

import com.glowskin.entities.Produit;

import java.util.List;

public interface IProduitService {
    public List<Produit> getAll();
    public Produit getById(Integer id);
    public List<Produit> getByCategorie(Integer categorieId);
    public List<Produit> search(String nom);
    public Produit ajouterProduit(Produit p);
    public Produit modifierProduit(Produit p);
    public void supprimerProduit(Integer id);
}
