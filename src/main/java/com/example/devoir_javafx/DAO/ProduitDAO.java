package com.example.devoir_javafx.DAO;

import com.example.devoir_javafx.models.Produit;
import config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class ProduitDAO {
    public void ajouterpro(Produit pro, EntityManager em){
        em.persist(pro);
    }
    public static List<Produit> getAll(){
        EntityManager em= FactoryJPA.getEntityManager();
        List<Produit> produits=em.createQuery("FROM Produit",Produit.class).getResultList();
        em.close();
        return produits;
    }
    public void UpdateProduit(Produit pro, EntityManager em){
        em.merge(pro);
    }
    public void Delete(Produit pro, EntityManager em){
        Produit todelete=em.merge(pro);
        em.remove(todelete);
    }
}









