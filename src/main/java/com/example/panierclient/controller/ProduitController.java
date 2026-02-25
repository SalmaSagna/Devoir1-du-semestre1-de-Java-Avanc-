package com.example.panierclient.controller;

import com.example.panierclient.Model.LignePanier;
import com.example.panierclient.Model.Panier;
import com.example.panierclient.Model.Produit;
import com.example.panierclient.Repository.ILignePanierDAO;
import com.example.panierclient.Repository.IPanierDAO;
import com.example.panierclient.Repository.IProduitDAO;
import com.example.panierclient.Repository.Implementation.LignePanierDAOImplement;
import com.example.panierclient.Repository.Implementation.PanierDAOImplement;
import com.example.panierclient.Repository.Implementation.ProduitDAOImplement;
import com.example.panierclient.Service.LignePanierService;
import com.example.panierclient.Service.PanierService;
import com.example.panierclient.Service.ProduitService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;

public class ProduitController {
    public IProduitDAO daoproduit = new ProduitDAOImplement();
    public ProduitService produitService = new ProduitService(daoproduit);
    public ILignePanierDAO daolignepanier = new LignePanierDAOImplement();
    public LignePanierService lignePanierService = new LignePanierService(daolignepanier);
    public IPanierDAO daopanier = new PanierDAOImplement();
    public PanierService panierService = new PanierService(daopanier);
    public Panier panier = new Panier();

    @FXML
    private TableView<Produit> tableProduit;

    @FXML
    private TableColumn<Produit,String> colId;

    @FXML
    private TableColumn<Produit,String> colLibelle;

    @FXML
    private TableColumn<Produit,Float> colPrix;

    @FXML
    private TableColumn<Produit,Integer> colQuantite;

    @FXML
    private TableColumn<Produit, LocalDate> colDatePeremption;

    @FXML
    private ObservableList<Produit> produits;

    @FXML
    private TextField txtLibelle;

    @FXML
    private TextField txtPrix;

    @FXML
    private TextField txtQuantite;

    @FXML
    private TextField txtNewQuantite;

    @FXML
    private DatePicker datePeremption;

    private Produit selectedProduit;

    @FXML
    private void initialize(){
        if(tableProduit!=null) {
            produits = FXCollections.observableList(produitService.getAllProduit());
            colId.setCellValueFactory(new PropertyValueFactory<>("id"));
            colLibelle.setCellValueFactory(new PropertyValueFactory<>("libelle"));
            colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
            colQuantite.setCellValueFactory(new PropertyValueFactory<>("quantite"));
            colDatePeremption.setCellValueFactory(new PropertyValueFactory<>("datePeremption"));
            tableProduit.setItems(produits);

            panierService.addPanier(panier);
        }
    }

    @FXML
    private void ajouterProduit(){
        if (!txtLibelle.getText().isBlank() && !txtQuantite.getText().isBlank() && !txtPrix.getText().isBlank() && datePeremption.getValue()!=null) {
            Produit p = new Produit();
            p.setLibelle(txtLibelle.getText());
            p.setQuantite(Integer.parseInt(txtQuantite.getText()));
            p.setPrixUnitaire(Integer.parseInt(txtPrix.getText()));
            p.setDatePeremtion(datePeremption.getValue());
            produitService.addProduit(p);
            refreshTable();
            clearInput();
            String titre = "Succés";
            String message = "Produit ajouté";
            Alert.AlertType type = Alert.AlertType.INFORMATION;
            showAlert(titre,message,type);
        }
        else {
            String titre = "Attention";
            String message = "Remplir tout les champs d'abord d'abord";
            Alert.AlertType type = Alert.AlertType.WARNING;
            showAlert(titre,message,type);
        }
    }

    private void refreshTable(){
        produits.clear();
        produits.addAll(produitService.getAllProduit());
        tableProduit.setItems(produits);
    }

    private void clearInput(){
        txtLibelle.clear();
        txtPrix.clear();
        txtQuantite.clear();
        datePeremption.setValue(null);
    }

    @FXML
    private Produit getselectedProduit(){
        selectedProduit = tableProduit.getSelectionModel().getSelectedItem();
        if (selectedProduit!=null) {
            txtLibelle.setText(selectedProduit.getLibelle());
            txtPrix.setText(String.valueOf(selectedProduit.getPrixUnitaire()));
            txtQuantite.setText(String.valueOf(selectedProduit.getQuantite()));
            datePeremption.setValue(selectedProduit.getDatePeremtion());
        }
        return selectedProduit;
    }

    private void showAlert(String titre, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void updateProduit(){
        if (selectedProduit!=null){
            if (!txtLibelle.getText().isBlank() && !txtQuantite.getText().isBlank() && !txtPrix.getText().isBlank() && datePeremption.getValue()!=null) {
                selectedProduit.setLibelle(txtLibelle.getText());
                selectedProduit.setQuantite(Integer.parseInt(txtQuantite.getText()));
                selectedProduit.setPrixUnitaire(Integer.parseInt(txtPrix.getText()));
                selectedProduit.setDatePeremtion(datePeremption.getValue());
                produitService.updateProduit(selectedProduit);
                refreshTable();
                clearInput();
                selectedProduit = null;
                String titre = "Succes";
                String message = "Modification réussi";
                Alert.AlertType type = Alert.AlertType.INFORMATION;
                showAlert(titre,message,type);
            }
            else {
                String titre = "Attention";
                String message = "Remplir tout les champs d'abord d'abord";
                Alert.AlertType type = Alert.AlertType.WARNING;
                showAlert(titre,message,type);
            }
        }
        else {
            String titre = "Attention";
            String message = "Selectionner le produit d'abord";
            Alert.AlertType type = Alert.AlertType.WARNING;
            showAlert(titre,message,type);
        }
    }

    @FXML
    private void deleteProduit(){
        if (selectedProduit!=null){
            produitService.deleteProduit(selectedProduit);
            refreshTable();
            clearInput();
            selectedProduit = null;
            String titre = "Succes";
            String message = "Suppression réussi";
            Alert.AlertType type = Alert.AlertType.INFORMATION;
            showAlert(titre,message,type);
        }
        else {
            String titre = "Attention";
            String message = "Selectionner l'etudiant d'abord";
            Alert.AlertType type = Alert.AlertType.WARNING;
            showAlert(titre,message,type);
        }
    }

    private void addLignePanierToPanier() {
        if (selectedProduit != null) {
            txtNewQuantite.setVisible(true);
            LignePanier lp = new LignePanier();
            if (txtNewQuantite.getText().isBlank()) {
                if (selectedProduit.getQuantite() <= Integer.parseInt(txtNewQuantite.getText())) {
                    lp.setProduit(selectedProduit);
                    lp.setPanier(panier);
                    lp.setQuantite(Integer.parseInt(txtNewQuantite.getText()));
                    selectedProduit.setQuantite(selectedProduit.getQuantite() - lp.getQuantite());
                    lignePanierService.addLignePanier(lp);
                    panier.getLignePaniers().add(lp);
                    panier.setLignePaniers(panier.getLignePaniers());
                    String titre = "Succes";
                    String message = "Ajout réussi";
                    Alert.AlertType type = Alert.AlertType.INFORMATION;
                    showAlert(titre,message,type);
                }
                else {
                    String titre = "Error";
                    String message = "Stock insuffisant";
                    Alert.AlertType type = Alert.AlertType.ERROR;
                    showAlert(titre,message,type);
                }
            }
            else {
                String titre = "Error";
                String message = "Renseigner la quantité à acheter";
                Alert.AlertType type = Alert.AlertType.ERROR;
                showAlert(titre,message,type);
            }
        } else {
            String titre = "Attention";
            String message = "Selectionner l'etudiant d'abord";
            Alert.AlertType type = Alert.AlertType.WARNING;
            showAlert(titre, message, type);
        }
    }
}

