package com.example.devoir_javafx.Controller;

import com.example.devoir_javafx.DAO.PanierDAO;
import com.example.devoir_javafx.Service.PanierService;
import com.example.devoir_javafx.models.Panier;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.util.Date;

public class PanierController {
    private final PanierService etudiantService = new PanierService(new PanierDAO());
    @FXML
    private TextField txtNompanier;
    @FXML
    private DatePicker datepanier;
    @FXML
    public void Add(){
        Panier pan=new Panier();
        pan.setNomcomplet(txtNompanier.getText());
        pan.setDatecreation((Date) datepanier.getDayCellFactory());
        PanierService.ajoutpa(pan);



    }
}
