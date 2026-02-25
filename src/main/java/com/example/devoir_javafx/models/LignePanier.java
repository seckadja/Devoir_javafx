package com.example.devoir_javafx.models;


import javax.persistence.*;

@Entity
    public class LignePanier {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;

        @ManyToOne
        @JoinColumn(name = "panier_id")
        private Panier panier;

        @ManyToOne
        @JoinColumn(name = "produit_id")
        private Produit produit;

        private int quantite;
    }

