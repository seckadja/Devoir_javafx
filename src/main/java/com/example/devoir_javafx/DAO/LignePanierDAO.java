package com.example.devoir_javafx.DAO;

import com.example.devoir_javafx.models.LignePanier;
import com.example.devoir_javafx.models.Produit;
import config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class LignePanierDAO {
    public void ajouterpan(LignePanier pan, EntityManager em){
        em.persist(pan);
    }
    public static List<LignePanier> getAll(){
        EntityManager em= FactoryJPA.getEntityManager();
        List<LignePanier> lpan=em.createQuery("FROM LignePanier",LignePanier.class).getResultList();
        em.close();
        return lpan;
    }
    public void UpdateLignepanier(LignePanier pan, EntityManager em){
        em.merge(pan);
    }
    public void DeleteLignepanier(LignePanier pan, EntityManager em){
        LignePanier todelete=em.merge(pan);
        em.remove(todelete);
    }
}
