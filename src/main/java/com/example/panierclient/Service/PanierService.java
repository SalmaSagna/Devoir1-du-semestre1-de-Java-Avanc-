package com.example.panierclient.Service;

import com.example.panierclient.Model.LignePanier;
import com.example.panierclient.Model.Panier;
import com.example.panierclient.Repository.ILignePanierDAO;
import com.example.panierclient.Repository.IPanierDAO;

import java.util.List;

public class PanierService {
    private final IPanierDAO dao;

    public PanierService(IPanierDAO dao) {
        this.dao = dao;
    }

    public void addPanier(Panier p){dao.add(p);}

    public void updatePanier(Panier p){dao.update(p);}
}
