package com.example.devoir_javafx.models;

import javax.persistence.*;
import java.util.Date;
import java.util.List;
@Entity
public class Panier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    public String getNomcomplet() {
        return Nomcomplet;
    }

    public void setNomcomplet(String nomcomplet) {
        Nomcomplet = nomcomplet;
    }

    public Date getDatecreation() {
        return Datecreation;
    }

    public void setDatecreation(Date datecreation) {
        Datecreation = datecreation;
    }

    private String Nomcomplet;
    private Date Datecreation;
    @OneToMany(mappedBy = "panier")
    private List<LignePanier> lignes;
}
