package com.glowskin.repositories;

import com.glowskin.entities.Commande;
import com.glowskin.enums.StatutCommande;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommandeRepo extends JpaRepository<Commande,Integer> {
    List<Commande> findByClientId(Integer clientId);
    List<Commande> findByPreparateurId(Integer preparateurId);
    List<Commande> findByLivreurId(Integer livreurId);
    List<Commande> findByStatutCommande(StatutCommande statut);
}
