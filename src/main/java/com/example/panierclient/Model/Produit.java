package com.example.panierclient.Model;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPro;
    private String libelle;
    private int quantite;
    private int prixUnitaire;
    private LocalDate datePeremtion;
    @OneToMany()
    @JoinColumn(name = "lignePanier")
    private List<LignePanier> lignePaniers;
}
