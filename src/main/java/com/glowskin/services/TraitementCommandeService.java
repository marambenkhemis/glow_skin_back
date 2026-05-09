package com.glowskin.services;

import com.glowskin.entities.Commande;
import com.glowskin.enums.StatutCommande;
import com.glowskin.repositories.CommandeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TraitementCommandeService implements  ITraitementCommandeService {
    @Autowired
    private CommandeRepo commandeRepo;

    @Override
    public List<Commande> ConsulterCommandes(StatutCommande status) {
        return commandeRepo.findByStatut(status);
    }

    @Override
    public void Livrer(int idCommande) {
       Commande commande=commandeRepo.findById(idCommande)
               .orElseThrow(() -> new RuntimeException("Commande introuvable"));
       if(commande.getStatutCommande()!=StatutCommande.PRETE){
           throw new RuntimeException("n'est pas en prete");
       }
       commande.setStatutCommande(StatutCommande.EN_LIVRAISON);
       commandeRepo.save(commande);
    }

    @Override
    public void CommencerPreparation(int idCommande) {
        Commande commande=commandeRepo.findById(idCommande)
                .orElseThrow(() -> new RuntimeException("Commande introuvable"));
        if(commande.getStatutCommande()!=StatutCommande.EN_PREPARATION){
            throw new RuntimeException("Commande déjà  traitée");
        }
        commande.setStatutCommande(StatutCommande.PRETE);
        commandeRepo.save(commande);

    }

    @Override
    public void Confirmer(int idCommande, boolean choix) {
        Commande commande = commandeRepo.findById(idCommande)
                .orElseThrow(()-> new RuntimeException("Commande introuvable"));
        if(commande.getStatutCommande()!=StatutCommande.EN_LIVRAISON){
            throw  new RuntimeException("Commande n'est pas en cours de livraison");
        }
        if(choix){
            commande.setStatutCommande(StatutCommande.LIVREE);
        }else{
            commande.setStatutCommande(StatutCommande.RETOURNEE);
        }
        commandeRepo.save(commande);
    }
}
