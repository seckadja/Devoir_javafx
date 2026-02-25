package com.example.devoir_javafx.DAO;

import com.example.devoir_javafx.models.Panier;

import javax.persistence.EntityManager;

public class PanierDAO {
    public void ajoutPanier(Panier pan, EntityManager em){
        em.persist(pan);
    }
}
