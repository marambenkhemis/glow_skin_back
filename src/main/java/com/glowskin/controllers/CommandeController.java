package com.glowskin.controllers;

import com.glowskin.dto.CommandeRequest;
import com.glowskin.entities.Commande;
import com.glowskin.enums.StatutCommande;
import com.glowskin.services.ICommandeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(
        origins = "http://localhost:4200",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
                RequestMethod.PATCH, RequestMethod.DELETE, RequestMethod.OPTIONS}
)
@RestController
@RequestMapping("/api/commandes")
@RequiredArgsConstructor
public class CommandeController {
    @Autowired
    private ICommandeService commandeService;
    @GetMapping
    public List<Commande> getAll() {
        return commandeService.getAll();
    }

    @GetMapping("/{id}")
    public Commande getById(@PathVariable("id") Integer id) {
        return commandeService.getById(id);
    }

    @GetMapping("/client/{clientId}")
    public List<Commande> getByClient(@PathVariable("clientId") Integer clientId) {
        return commandeService.getByClient(clientId);
    }

    @GetMapping("/livreur/{livreurId}")
    public List<Commande> getByLivreur(@PathVariable("livreurId") Integer livreurId) {
        return commandeService.getByLivreur(livreurId);
    }

    @GetMapping("/preparateur/{prepId}")
    public List<Commande> getByPreparateur(@PathVariable("prepId") Integer prepId) {
        return commandeService.getByPreparateur(prepId);
    }

    @GetMapping("/statut")
    public List<Commande> getByStatut(@RequestParam StatutCommande statut) {
        return commandeService.getByStatut(statut);
    }
    @PostMapping
    public Commande creerCommande(@RequestBody CommandeRequest commandeRequest){
        return commandeService.CreerCommande(commandeRequest);}
    //preparation
    @PutMapping("/{id}/assigner-preparateur/{prepId}")
    public Commande assignerPreparateur(@PathVariable("id") Integer id, @PathVariable("prepId") Integer prepId) {
        return commandeService.assignerPreparateur(id, prepId);
    }

    @PutMapping("/commencer-preparation/{id}")
    public Commande commencerPreparation(@PathVariable("id") Integer id) {
        return commandeService.CommencerPreparation(id);
    }

    @PutMapping("/prete/{id}")
    public Commande marquerPrete(@PathVariable("id") Integer id) {
        return commandeService.marquerPrete(id);
    }
    //Livraison
    @PutMapping("/{id}/assigner-livreur/{livreurId}")
    public Commande assignerLivreur(@PathVariable("id") Integer id, @PathVariable("livreurId") Integer livreurId) {
        return commandeService.assignerLivreur(id, livreurId);
    }

    @PutMapping("/demarrer-livraison/{id}")
    public Commande demarrerLivraison(@PathVariable("id") Integer id) {
        return commandeService.demarrerLivraison(id);
    }

    @PutMapping("/confirmer-livraison/{id}")
    public Commande confirmerLivraison(@PathVariable("id") Integer id, @RequestParam boolean confirme) {
        return commandeService.confirmerLivraison(id, confirme);
    }

    @PutMapping("/refuser/{id}")
    public Commande refuserCommande(@PathVariable("id") Integer id) {
        return commandeService.refuserCommande(id);
    }
    //validation/annulation
    @PutMapping("/valider/{id}")
    public Commande valider(@PathVariable("id") Integer id) {
        return commandeService.ValiderCommande(id);
    }

    @PutMapping("/annuler/{id}")
    public Commande annuler(@PathVariable("id") Integer id) {
        return commandeService.AnnulerCommande(id);
    }
}
