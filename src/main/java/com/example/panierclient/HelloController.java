package com.example.panierclient;

import com.example.panierclient.Utilitaires.Navigation;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private StackPane stackPane;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    private void showListProduit(){
        Navigation.loadView("listProduit.fxml",stackPane);
    }

    @FXML
    public void showAddPanier(){
        Navigation.loadView("ListeLignePanier.fxml",stackPane);
    }
}