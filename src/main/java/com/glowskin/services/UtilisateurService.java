package com.glowskin.services;

import com.glowskin.entities.*;
import com.glowskin.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UtilisateurService implements IUtilisateurService{

    @Autowired
    private UtilisateurRepo utilisateurRepo;
    @Autowired
    private ClientRepo clientRepo;
    @Autowired
    private LivreurRepo livreurRepo;
    @Autowired
    private PreparateurRepo preparateurRepo;
    @Autowired
    private AdministrateurRepo administrateurRepo;

    @Override
    public List<Utilisateur> getAll() {
        return utilisateurRepo.findAll();
    }

    @Override
    public Utilisateur getById(Integer id) {
        return utilisateurRepo.findById(id).orElseThrow(()->new RuntimeException("Utilisateur non trouvé"));
    }

    @Override
    public void supprimerUtilisateur(Integer id) {
        Utilisateur u=getById(id);
        utilisateurRepo.deleteById(id);
    }

    @Override
    public Utilisateur toggleActif(Integer id) {
        Utilisateur u=getById(id);
        u.setActif(!u.isActif());
        return utilisateurRepo.save(u);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepo.findAll();
    }

    @Override
    public List<Livreur> getAllLivreurs() {
        return livreurRepo.findAll();
    }

    @Override
    public List<Preparateur> getAllPreparateurs() {
        return preparateurRepo.findAll();
    }

    @Override
    public List<Administrateur> getAllAdmins() {
        return administrateurRepo.findAll();
    }

    @Override
    public Livreur ajouterLivreur(Livreur l) {
        if(utilisateurRepo.findByEmail(l.getEmail()).isPresent())
            throw new RuntimeException("Email déjà utilisé");
        l.setActif(true);
        return livreurRepo.save(l);
    }

    @Override
    public Livreur modifierLivreur(Livreur l) {
        livreurRepo.findById(l.getId())
                .orElseThrow(() -> new RuntimeException("Livreur non trouvé"));
        return livreurRepo.save(l);
    }

    @Override
    public Preparateur ajouterPreparateur(Preparateur p) {
        if (utilisateurRepo.findByEmail(p.getEmail()).isPresent())
            throw new RuntimeException("Email déjà utilisé");
        p.setActif(true);
        return preparateurRepo.save(p);
    }

    @Override
    public Preparateur modifierPreparateur(Preparateur p) {
        preparateurRepo.findById(p.getId())
                .orElseThrow(() -> new RuntimeException("Préparateur non trouvé"));
        return preparateurRepo.save(p);
    }
}
