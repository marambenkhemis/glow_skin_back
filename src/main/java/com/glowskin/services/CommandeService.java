package com.glowskin.services;

import com.glowskin.entities.Commande;
import com.glowskin.entities.LigneCommande;
import com.glowskin.enums.StatutCommande;
import com.glowskin.repositories.CommandeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommandeService implements  ICommandeService {
    @Autowired
    private CommandeRepo commandeRepo;
    @Override
    public void CreerComande(Commande commande) {
        commande.setDateCommande(LocalDateTime.now());
         commande.setStatutCommande(StatutCommande.EN_ATTENTE);
         commande.setMontantTotal(CalculerTotal(commande.getId()));
         commandeRepo.save(commande);

    }

    @Override
    public void ValiderCommande(int idCommande) {
        Commande commande=commandeRepo.findById(idCommande)
                .orElseThrow(()-> new RuntimeException("Commande untrovable"));
        commande.setStatutCommande(StatutCommande.EN_PREPARATION);
        commandeRepo.save(commande);

    }

    @Override
    public void AnnulerCommande(int idCommande) {
        Commande commande=commandeRepo.findById(idCommande)
                .orElseThrow(()-> new RuntimeException("Commande untrovable"));
        commande.setStatutCommande(StatutCommande.ANNULEE);
        commandeRepo.save(commande);

    }

    @Override
    public double CalculerTotal(int idCommande) {
        Commande commande=commandeRepo.findById(idCommande)
                .orElseThrow(()-> new RuntimeException("Commande untrovable"));
        List<LigneCommande> lignes=commande.getLignes();
        if(lignes.size()==0) {
            return 0;
        }
        int s=0;
        for(LigneCommande ligneCommande:lignes){
            s+=ligneCommande.calculTotal();
        }
        return s;
    }

    @Override
    public void MettreAJourStock(int idCommande) {
//idk how to do this
    }
}
