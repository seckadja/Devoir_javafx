package com.example.devoir_javafx.Service;

import com.example.devoir_javafx.DAO.LignePanierDAO;
import com.example.devoir_javafx.DAO.ProduitDAO;
import com.example.devoir_javafx.models.LignePanier;
import com.example.devoir_javafx.models.Produit;
import config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class LignePanierService {
    private static LignePanierDAO dao = new LignePanierDAO();
    public LignePanierService (LignePanierDAO lignepanierDAO) { }
    public static void Ajout(LignePanier lpan) {
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        dao.ajouterpan(lpan, em);
        em.getTransaction().commit();
    }
    public static List<LignePanier> getAll(){
        EntityManager em=FactoryJPA.getEntityManager();
        try{
            return em.createQuery("FROM LignePanier",LignePanier.class).getResultList();
        }finally{
            em.close();
        }
    }
    public static void modifielpan(LignePanier lpan){
        EntityManager em =FactoryJPA.getEntityManager();
        em.getTransaction().begin();
        em.merge(lpan);
        dao.UpdateLignepanier(lpan, em);
        em.getTransaction().commit();
    }
    public static void supprimer(LignePanier lpan){
        EntityManager em =FactoryJPA.getEntityManager();
        em.getTransaction().begin();
        dao.DeleteLignepanier(lpan,em);
        em.getTransaction().commit();
    }
}
