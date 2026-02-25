package com.example.panierclient.Repository.Implementation;

import com.example.panierclient.Model.LignePanier;
import com.example.panierclient.Repository.ILignePanierDAO;

public class LignePanierDAOImplement extends GenericDAOImplement<LignePanier>  implements ILignePanierDAO {
    public LignePanierDAOImplement() {
        super(LignePanier.class);
    }
}
