package com.glowskin.services;

import com.glowskin.entities.Categorie;
import com.glowskin.repositories.CategorieRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategorieService implements ICategorieService {

    @Autowired
    private CategorieRepo categorieRepo;

    @Override
    public List<Categorie> getAll() {
        return categorieRepo.findAll();
    }

    @Override
    public Categorie getById(Integer id) {
        return categorieRepo.findById(id).orElseThrow(() -> new RuntimeException("categorie non trouvé"));
    }

    @Override
    public Categorie ajouterCategorie(Categorie c) {
        return categorieRepo.save(c);
    }

    @Override
    public Categorie modifierCategorie(Categorie c) {
            // make sure id exists before saving
            categorieRepo.findById(c.getId())
                    .orElseThrow(() -> new RuntimeException("Categorie non trouvé"));
            return categorieRepo.save(c);

    }

    @Override
    public void supprimerCategorie(Integer id) {
        Categorie categorie = categorieRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Categorie introuvable"));

        if (!categorie.getProduits().isEmpty()) {
            throw new RuntimeException(
                    "Impossible de supprimer une catégorie contenant des produits"
            );
        }
        categorieRepo.deleteById(id);
    }
}
