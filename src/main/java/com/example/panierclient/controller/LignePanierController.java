package com.example.panierclient.controller;

import com.example.panierclient.Model.LignePanier;
import com.example.panierclient.Model.Produit;
import com.example.panierclient.Repository.ILignePanierDAO;
import com.example.panierclient.Repository.Implementation.LignePanierDAOImplement;
import com.example.panierclient.Service.LignePanierService;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class LignePanierController {
    public ILignePanierDAO daolignepanier = new LignePanierDAOImplement();
    public LignePanierService lignePanierService = new LignePanierService(daolignepanier);

    @FXML
    private TableView<LignePanier> lignePaniers;

    @FXML
    private TableColumn<LignePanier,Integer> colId;

    @FXML
    private TableColumn<LignePanier,String> colProduit;

    @FXML
    private TableColumn<LignePanier,Integer> colQuantite;

    @FXML
    private TextField txtLibelle;

    @FXML
    private TextField txtPrix;

    @FXML
    private TextField txtNewQuantite;

    @FXML
    private DatePicker datePeremption;

    private Produit selectedProduit;
}
