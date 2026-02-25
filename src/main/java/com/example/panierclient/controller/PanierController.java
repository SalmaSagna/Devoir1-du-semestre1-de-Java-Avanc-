package com.example.panierclient.controller;

import com.example.panierclient.Repository.ILignePanierDAO;
import com.example.panierclient.Repository.Implementation.LignePanierDAOImplement;
import com.example.panierclient.Service.LignePanierService;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PanierController {
    public ILignePanierDAO daolignepanier = new LignePanierDAOImplement();
    public LignePanierService lignePanierService = new LignePanierService(daolignepanier);

    public void genererPDFEmprunt(Emprunt emprunt, String nomFichier) {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream(nomFichier));
            document.open();

            // Stylisation
            Font titleFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 18);
            Font subTitleFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 14);
            Font normalFont = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);

            // Contenu du PDF
            document.add(new Paragraph("NOM DE LA BIBLIOTHÈQUE : La bibliotheque de ISI", titleFont));
            document.add(new Paragraph("----------------------------------------------------------"));
            document.add(new Paragraph("FICHE D'EMPRUNT", titleFont));
            document.add(new Paragraph("\n\n"));

            document.add(new Paragraph("Informations Étudiant:", subTitleFont));
            document.add(new Paragraph("Matricule : " + emprunt.getEtudiant().getMatricule(), normalFont));
            document.add(new Paragraph("Étudiant : " + emprunt.getEtudiant().getPrenom() + " " + emprunt.getEtudiant().getNom(), normalFont));
            document.add(new Paragraph("Email : " + emprunt.getEtudiant().getEmail(), normalFont));
            document.add(new Paragraph("\n\n"));

            document.add(new Paragraph("Informations Livre:", subTitleFont));
            document.add(new Paragraph("ISBN : " + emprunt.getLivre().getIsbn(), normalFont));
            document.add(new Paragraph("Livre : " + emprunt.getLivre().getTitre(), normalFont));
            document.add(new Paragraph("Auteur : " + emprunt.getLivre().getAuteur(), normalFont));
            document.add(new Paragraph("\n\n"));

            document.add(new Paragraph("Dates:", subTitleFont));
            document.add(new Paragraph("Date d'emprunt : " + emprunt.getDateEmprunt(), normalFont));
            document.add(new Paragraph("Date de retour prévue : " + emprunt.getDateRetour(), normalFont));
            document.add(new Paragraph("\n\n"));

            String dateGen = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
            document.add(new Paragraph("Document généré le : " + dateGen, FontFactory.getFont(FontFactory.TIMES_ITALIC, 10)));

            document.close();
            System.out.println("PDF généré avec succès : " + nomFichier);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
