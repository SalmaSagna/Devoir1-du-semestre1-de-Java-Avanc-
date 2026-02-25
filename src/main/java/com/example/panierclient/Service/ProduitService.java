package com.example.panierclient.Service;

import com.example.panierclient.Model.Produit;
import com.example.panierclient.Repository.IProduitDAO;

import java.util.List;

public class ProduitService {
    private final IProduitDAO dao;

    public ProduitService(IProduitDAO dao) {
        this.dao = dao;
    }

    public void addProduit(Produit p){dao.add(p);}

    public List<Produit> getAllProduit(){return dao.getAll();}

    public void updateProduit(Produit p){dao.update(p);}

    public void deleteProduit(Produit p){dao.delete(p);}
}