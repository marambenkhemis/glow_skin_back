package com.glowskin.repositories;

import com.glowskin.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduitRepo extends JpaRepository<Produit,Integer> {
    List<Produit> findByAdministrateurId(Integer administrateurId);
    List<Produit> findByCategorieId(Integer categorieId);
    List<Produit> findByNomContainingIgnoreCase(String nom);
    List<Produit> findByPrixBetween (double min,double max);
}
