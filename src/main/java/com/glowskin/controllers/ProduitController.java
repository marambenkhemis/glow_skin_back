package com.glowskin.controllers;

import com.glowskin.entities.Produit;
import com.glowskin.services.IProduitService;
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
@RequestMapping("/api/produits")
@RequiredArgsConstructor
public class ProduitController {
    @Autowired
    private IProduitService produitService;

    @GetMapping("/all")
    public List<Produit> getall(){return produitService.getAll();}

    @GetMapping("/{id}")
    public Produit getById(@PathVariable("id") int id){return produitService.getById(id);}

    @GetMapping("/bycategorie/{id}")
    public List<Produit> getByCategorie(@PathVariable("id") int id){return produitService.getByCategorie(id);}

    @GetMapping("/nom")
    public List<Produit> search(@RequestParam("nom") String nom){return produitService.search(nom);}

    @PostMapping
    public Produit ajouterProduit(@RequestBody Produit p){return produitService.ajouterProduit(p);}

    @PutMapping("/{id}")
    public Produit modifierProduit(@PathVariable Integer id, @RequestBody Produit p) {
        p.setId(id);
        return produitService.modifierProduit(p);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerProduit(@PathVariable("id") int id){ produitService.supprimerProduit(id);}



}
