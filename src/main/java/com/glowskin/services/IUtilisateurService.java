package com.glowskin.services;

import com.glowskin.entities.*;

import java.util.List;

public interface IUtilisateurService {
    List<Utilisateur> getAll();
    Utilisateur getById(Integer id);
    void supprimerUtilisateur(Integer id);
    Utilisateur toggleActif(Integer id);
    List<Client> getAllClients();
    List<Livreur> getAllLivreurs();
    List<Preparateur> getAllPreparateurs();
    List<Administrateur> getAllAdmins();
    Livreur ajouterLivreur(Livreur l);
    Livreur modifierLivreur(Livreur l);
    Preparateur ajouterPreparateur(Preparateur p);
    Preparateur modifierPreparateur(Preparateur p);
}
