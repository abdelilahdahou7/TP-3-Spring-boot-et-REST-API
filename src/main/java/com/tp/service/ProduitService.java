package com.tp.service;

import com.tp.model.Produit;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProduitService {

    private final List<Produit> produits = new ArrayList<>();
    private long nextId = 1;

    public ProduitService() {
        createProduit(new Produit(null, "Produit 1", "Description 1", 10.0));
        createProduit(new Produit(null, "Produit 2", "Description 2", 20.0));
        createProduit(new Produit(null, "Produit 3", "Description 3", 30.0));
    }

    public List<Produit> getAllProduits() {
        return produits;
    }

    public Produit getProduitById(Long id) {
        return produits.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Produit createProduit(Produit produit) {
        produit.setId(nextId++);
        produits.add(produit);
        return produit;
    }

    public Produit updateProduit(Long id, Produit produitDetails) {
        Produit produit = getProduitById(id);
        if (produit != null) {
            produit.setNom(produitDetails.getNom());
            produit.setDescription(produitDetails.getDescription());
            produit.setPrix(produitDetails.getPrix());
        }
        return produit;
    }

    public void deleteProduit(Long id) {
        produits.removeIf(p -> p.getId().equals(id));
    }

    public List<Produit> searchProduits(String nom) {
        return produits.stream()
                .filter(p -> p.getNom().toLowerCase().contains(nom.toLowerCase()))
                .collect(Collectors.toList());
    }
}
