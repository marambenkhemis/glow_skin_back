package com.glowskin.controllers;

import com.glowskin.entities.Client;
import com.glowskin.entities.Livreur;
import com.glowskin.entities.Preparateur;
import com.glowskin.entities.Utilisateur;
import com.glowskin.services.IUtilisateurService;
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
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UtilisateurController {
    @Autowired
    private IUtilisateurService utilisateurService;

    @GetMapping
    public List<Utilisateur> getAll() {
        return utilisateurService.getAll();
    }

    @GetMapping("/{id}")
    public Utilisateur getById(@PathVariable Integer id) {
        return utilisateurService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Integer id){
        utilisateurService.supprimerUtilisateur(id);
    }

    @PatchMapping("/{id}/toggle-actif")
    public Utilisateur toggleActif(@PathVariable Integer id){
        return utilisateurService.toggleActif(id);
    }

    @GetMapping("/clients")
    public List<Client> getAllClients() {
        return utilisateurService.getAllClients();
    }

    @GetMapping("/livreurs")
    public List<Livreur> getAllLivreurs() {
        return utilisateurService.getAllLivreurs();
    }

    @GetMapping("/preparateurs")
    public List<Preparateur> getAllPreparateurs() {
        return utilisateurService.getAllPreparateurs();
    }

    @PostMapping("/livreurs")
    public Livreur ajouterLivreur(@RequestBody Livreur l){
        return utilisateurService.ajouterLivreur(l);
    }

    @PutMapping("/livreurs/{id}")
    public Livreur modifierLivreur(@PathVariable Integer id,@RequestBody Livreur l){
        l.setId(id);
        return utilisateurService.modifierLivreur(l);
    }

    @PostMapping("/preparateurs")
    public Preparateur ajouterPreparateur(@RequestBody Preparateur p){
        return utilisateurService.ajouterPreparateur(p);
    }

    @PutMapping("/preparateurs/{id}")
    public Preparateur modifierPreparateur(@PathVariable Integer id,@RequestBody Preparateur p){
        p.setId(id);
        return utilisateurService.modifierPreparateur(p);
    }
}
