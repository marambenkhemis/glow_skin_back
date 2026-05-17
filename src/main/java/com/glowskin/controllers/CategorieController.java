package com.glowskin.controllers;

import com.glowskin.entities.Categorie;
import com.glowskin.services.ICategorieService;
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
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategorieController {
    @Autowired
    private ICategorieService categorieService;
    @GetMapping
    public List<Categorie> getAll() {
        return categorieService.getAll();
    }
    @GetMapping("/{id}")
    public Categorie getById(@PathVariable("id") Integer id) {
        return categorieService.getById(id);
    }
    @PostMapping
    public Categorie ajouter(@RequestBody Categorie c) {
        return categorieService.ajouterCategorie(c);
    }
    @PutMapping("/{id}")
    public Categorie modifier(@PathVariable Integer id, @RequestBody Categorie c) {
        c.setId(id); // important
        return categorieService.modifierCategorie(c);
    }
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Integer id) {
        categorieService.supprimerCategorie(id);
    }
}
