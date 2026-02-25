package com.example.devoir_javafx.Service;

import com.example.devoir_javafx.DAO.PanierDAO;
import com.example.devoir_javafx.models.Panier;
import config.FactoryJPA;

import javax.persistence.EntityManager;

public class PanierService {
    private static PanierDAO dao = null;

    public PanierService(PanierDAO panierDAO) {
    }

    public static void ajoutpa(Panier pa) {
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        dao.ajoutPanier(pa, em);
        em.getTransaction().commit();
    }
}
