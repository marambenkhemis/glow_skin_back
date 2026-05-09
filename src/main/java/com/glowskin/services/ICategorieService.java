package com.glowskin.services;

import com.glowskin.entities.Categorie;

import java.util.List;

public interface ICategorieService {
    List<Categorie> getAll();
    Categorie getById(Integer id);
    Categorie ajouterCategorie(Categorie c);
    Categorie modifierCategorie(Categorie c);
    void supprimerCategorie(Integer id);
}
