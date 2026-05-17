package com.glowskin.services;

import com.glowskin.dto.CommandeRequest;
import com.glowskin.entities.*;
import com.glowskin.enums.StatutCommande;
import com.glowskin.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommandeService implements  ICommandeService {
    @Autowired
    private CommandeRepo commandeRepo;
    @Autowired
    private ClientRepo clientRepo;
    @Autowired
    private ProduitRepo produitRepo;
    @Autowired
    private PreparateurRepo preparateurRepo;
    @Autowired
    private LivreurRepo livreurRepo;

    @Override
    public Commande CreerCommande(CommandeRequest req) {
        Client client = clientRepo.findById(req.getClientId())
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));

        String adresse = (req.getAdresseLivraison() != null && !req.getAdresseLivraison().isBlank())
                ? req.getAdresseLivraison() : client.getAdresse();

        Commande commande = new Commande();
        commande.setReference("CMD" + String.format("%03d", commandeRepo.count() + 1));
        commande.setDateCommande(LocalDateTime.now());
        commande.setStatutCommande(StatutCommande.EN_ATTENTE);
        commande.setAdresseLivraison(adresse);
        commande.setModePaiement(req.getModePaiement());
        commande.setClient(client);
        Commande savedCommande = commandeRepo.save(commande);
        List<LigneCommande> lignes = new ArrayList<>();
        for (CommandeRequest.LigneRequest lr : req.getLignes()) {
            Produit p = produitRepo.findById(lr.getProduitId())
                    .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
            p.setStock(p.getStock()-lr.getQuantite());
            produitRepo.save(p);
            LigneCommande lc = new LigneCommande();
            lc.setProduit(p);
            lc.setQuantite(lr.getQuantite());
            lc.setCommande(savedCommande);
            lignes.add(lc);
        }

        savedCommande.setLignes(lignes);
        savedCommande.setMontantTotal(calculerTotal(lignes));
        return commandeRepo.save(savedCommande);
    }

    private double calculerTotal(List<LigneCommande> lignes) {
        double total=lignes.stream().mapToDouble(LigneCommande::calculTotal).sum();
        total += 7.00;
        return total;
    }

    private void mettreAJourStock(List<LigneCommande> lignes) {
        for(LigneCommande lc:lignes){
            Produit p=lc.getProduit();
            if(p.getStock() < lc.getQuantite()){
                throw new RuntimeException("Stock insufissant pour:" + p.getNom());
            }
            p.setStock(p.getStock()-lc.getQuantite());
            produitRepo.save(p);
        }
    }

    @Override
    public Commande ValiderCommande(Integer idCommande) {
        Commande commande=getById(idCommande);
        if(commande.getStatutCommande()!=StatutCommande.EN_ATTENTE)
            throw new RuntimeException("La commande n'est pas en attente");
        mettreAJourStock(commande.getLignes());
        commande.setStatutCommande(StatutCommande.EN_PREPARATION);
       return commandeRepo.save(commande);

    }

    @Override
    public Commande AnnulerCommande(Integer idCommande) {
        Commande commande=getById(idCommande);
        if(commande.getStatutCommande()!=StatutCommande.EN_ATTENTE)
            throw new RuntimeException("Seules les commandes en attentre peuvent être validée");
        commande.setStatutCommande(StatutCommande.ANNULEE);
       return commandeRepo.save(commande);

    }

    @Override
    public Commande assignerPreparateur(Integer commandeId, Integer preparateurId) {
        Commande c = commandeRepo.findById(commandeId)
                .orElseThrow(() -> new RuntimeException("Commande introuvable"));
        if(c.getStatutCommande()!=StatutCommande.EN_ATTENTE)
            throw new RuntimeException("La commande doit être en attente pour commencer préparation");
        Preparateur prep = preparateurRepo.findById(preparateurId)
                .orElseThrow(() -> new RuntimeException("Préparateur introuvable"));
        c.setPreparateur(prep);
        c.setStatutCommande(StatutCommande.EN_PREPARATION);
        return commandeRepo.save(c);
    }

    @Override
    public Commande CommencerPreparation(Integer idCommande) {
        Commande commande=getById(idCommande);
        if(commande.getStatutCommande()!=StatutCommande.EN_PREPARATION){
            throw new RuntimeException("Commande n'est pas en préparation");
        }
        return commandeRepo.save(commande);
    }

    @Override
    public Commande marquerPrete(Integer idCommande) {
        Commande c=getById(idCommande);
        if(c.getStatutCommande()!=StatutCommande.EN_PREPARATION)
            throw new RuntimeException("La commande n'est pas en préparation");
        c.setStatutCommande(StatutCommande.PRETE);
        return commandeRepo.save(c);
    }

    @Override
    public Commande assignerLivreur(Integer commandeId, Integer livreurId) {
        Commande c = commandeRepo.findById(commandeId)
                .orElseThrow(() -> new RuntimeException("Commande introuvable"));
        if(c.getStatutCommande()!=StatutCommande.PRETE)
            throw new RuntimeException("La commande doit être prête avant assignation");
        Livreur livreur = livreurRepo.findById(livreurId)
                .orElseThrow(() -> new RuntimeException("Préparateur introuvable"));
        c.setLivreur(livreur);
        c.setStatutCommande(StatutCommande.EN_LIVRAISON);
        return commandeRepo.save(c);
    }

    @Override
    public Commande confirmerLivraison(Integer commandeId, boolean confirme) {
        Commande c=getById(commandeId);
        if (c.getStatutCommande() != StatutCommande.EN_LIVRAISON)
            throw new RuntimeException("La commande n'est pas en livraison");
        if (confirme) {
            c.setStatutCommande(StatutCommande.LIVREE);
            c.setDateLivraison(LocalDateTime.now());
        } else {
            c.setStatutCommande(StatutCommande.RETOURNEE);
        }
        return commandeRepo.save(c);
    }

    @Override
    public Commande demarrerLivraison(Integer commandeId) {
        Commande c=getById(commandeId);
        if(c.getStatutCommande()!=StatutCommande.EN_LIVRAISON)
            throw new RuntimeException("La commande n'est pas assigné à la livraison");
        return commandeRepo.save(c);
    }
    @Override
    public Commande refuserCommande(Integer commandeId) {
        Commande c=getById(commandeId);
        if (c.getStatutCommande() != StatutCommande.EN_LIVRAISON)
            throw new RuntimeException("La commande n'est pas en livraison");
        c.setLivreur(null);
        c.setStatutCommande(StatutCommande.PRETE);
        return commandeRepo.save(c);
    }

    @Override
    public List<Commande> getAll() {
        return commandeRepo.findAll();
    }

    @Override
    public List<Commande> getByClient(Integer clientId) {
        return commandeRepo.findByClientId(clientId);
    }

    @Override
    public List<Commande> getByLivreur(Integer livreurId) {
        return commandeRepo.findByLivreurId(livreurId);
    }

    @Override
    public List<Commande> getByPreparateur(Integer preparateurId) {
        return commandeRepo.findByPreparateurId(preparateurId);
    }

    @Override
    public List<Commande> getByStatut(StatutCommande statutCommande) {
        return commandeRepo.findByStatutCommande(statutCommande);
    }

    @Override
    public Commande getById(Integer id) {
        return commandeRepo.findById(id).orElseThrow(()->new RuntimeException("commande non trouvé"));
    }

}
