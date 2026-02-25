package com.example.panierclient.Service;

import com.example.panierclient.Model.LignePanier;
import com.example.panierclient.Model.Produit;
import com.example.panierclient.Repository.ILignePanierDAO;
import com.example.panierclient.Repository.IProduitDAO;

import java.util.List;

public class LignePanierService {
    private final ILignePanierDAO dao;

    public LignePanierService(ILignePanierDAO dao) {
        this.dao = dao;
    }

    public void addLignePanier(LignePanier p){dao.add(p);}

    public List<LignePanier> getAllLignePanier(){return dao.getAll();}

    public void updateLignePanier(LignePanier p){dao.update(p);}

    public void deleteLignePanier(LignePanier p){dao.delete(p);}
}
