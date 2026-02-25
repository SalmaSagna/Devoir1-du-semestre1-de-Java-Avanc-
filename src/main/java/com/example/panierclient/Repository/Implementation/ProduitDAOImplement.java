package com.example.panierclient.Repository.Implementation;

import com.example.panierclient.Model.Produit;
import com.example.panierclient.Repository.IProduitDAO;

public class ProduitDAOImplement extends GenericDAOImplement<Produit>  implements IProduitDAO {
    //Reçoit les methodes de GenericDAOImplement et peut ajouter ces propes methodes
    //Mais Override les methodes de ICategorieDAO

    public ProduitDAOImplement() {
        super(Produit.class);
    }

    @Override
    public void addLignePagnier(Produit p) {

    }
}
