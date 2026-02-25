package com.example.devoir_javafx.models;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
public class Produit {
    public int getIdpro() {
        return idpro;
    }

    public void setIdpro(int idpro) {
        this.idpro = idpro;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public Date getDateperemption() {
        return dateperemption;
    }

    public void setDateperemption(Date dateperemption) {
        this.dateperemption = dateperemption;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idpro;
    private String libelle;
    private int quantite;
    private Double prix;
    private Date dateperemption;

    @OneToMany(mappedBy = "produit")
    private List<LignePanier> lignes;
}






