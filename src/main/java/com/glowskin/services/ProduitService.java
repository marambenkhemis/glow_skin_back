package com.glowskin.services;

import com.glowskin.entities.Produit;
import com.glowskin.repositories.ProduitRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProduitService implements IProduitService{
    @Autowired
    private ProduitRepo produitRepo;

    @Override
    public List<Produit> getAll() {
        return produitRepo.findAll();
    }

    @Override
    public Produit getById(Integer id) {
        return produitRepo.findById(id).orElseThrow(()->new RuntimeException("produit non trouvé"));
    }

    @Override
    public List<Produit> getByCategorie(Integer categorieId) {
        return produitRepo.findByCategorieId(categorieId);
    }

    @Override
    public List<Produit> search(String nom) {
        return produitRepo.findByNomContainingIgnoreCase(nom);
    }

    @Override
    public Produit ajouterProduit(Produit p) {
        return produitRepo.save(p);
    }

    @Override
    public Produit modifierProduit(Produit p) {
        // make sure id exists before saving
        produitRepo.findById(p.getId())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        return produitRepo.save(p);
    }

    @Override
    public void supprimerProduit(Integer id) {
        getById(id);
        produitRepo.deleteById(id);
    }
}
