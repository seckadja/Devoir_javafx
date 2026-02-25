package com.example.devoir_javafx.Service;

import com.example.devoir_javafx.DAO.ProduitDAO;
import com.example.devoir_javafx.models.Produit;
import config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class ProduitService {
    private static ProduitDAO dao = new ProduitDAO();
    public ProduitService(ProduitDAO produitDAO) { }

    public static void Ajout(Produit pro) {
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        dao.ajouterpro(pro, em);
        em.getTransaction().commit();
    }
    public static List<Produit> getAll(){
        EntityManager em=FactoryJPA.getEntityManager();
        try{
            return em.createQuery("FROM Etudiant",Produit.class).getResultList();
        }finally{
            em.close();
        }
    }
    public static void modifiepro(Produit pro){
        EntityManager em =FactoryJPA.getEntityManager();
        em.getTransaction().begin();
        em.merge(pro);
        dao.UpdateProduit(pro, em);
        em.getTransaction().commit();
    }
    public static void supprimer(Produit pro){
        EntityManager em =FactoryJPA.getEntityManager();
        em.getTransaction().begin();
        dao.Delete(pro,em);
        em.getTransaction().commit();
    }
}












