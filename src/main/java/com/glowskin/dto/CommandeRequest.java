package com.glowskin.dto;

import lombok.Data;

import java.util.List;

@Data
public class CommandeRequest {
    private Integer clientId;
    private String adresseLivraison;
    private String modePaiement;
    private List<LigneRequest> lignes;

    @Data
    public static class LigneRequest{
        private Integer produitId;
        private int quantite;
    }
}
