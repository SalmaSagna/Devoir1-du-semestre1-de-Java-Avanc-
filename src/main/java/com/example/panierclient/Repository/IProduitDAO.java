package com.example.panierclient.Repository;

import com.example.panierclient.Model.Produit;

public interface IProduitDAO extends GenericDAO<Produit>{
    void addLignePagnier(Produit p);
}
