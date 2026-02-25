package com.example.panierclient.Repository.Implementation;

import com.example.panierclient.Model.LignePanier;
import com.example.panierclient.Model.Panier;
import com.example.panierclient.Repository.ILignePanierDAO;
import com.example.panierclient.Repository.IPanierDAO;

public class PanierDAOImplement  extends GenericDAOImplement<Panier>  implements IPanierDAO {
    public PanierDAOImplement() {
        super(Panier.class);
    }
}
