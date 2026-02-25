package com.example.devoir_javafx.Controller;

import com.example.devoir_javafx.DAO.ProduitDAO;
import com.example.devoir_javafx.Service.ProduitService;
import com.example.devoir_javafx.models.Produit;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Date;
import java.util.List;

public class ProduitController {
    private final ProduitService produitService = new ProduitService(new ProduitDAO());
    @FXML
    private TextField txtlibelle;
    @FXML
    private TextField txtqte;
    @FXML
    private TextField txtprix;
    @FXML
    private DatePicker datepro;

    @FXML
    private TableColumn<Produit, Integer> columnId;
    @FXML
    private TableView<Produit> tableproduits;
    @FXML
    private TableColumn<Produit, String> columnLibel;
    @FXML
    private TableColumn<Produit, String> columnqte;
    @FXML
    private TableColumn<Produit, String> columnprix;
    @FXML
    private TableColumn<Produit, String> columnDate;

    @FXML
    public void Add(){
        Produit prod=new Produit();
        prod.setLibelle(txtlibelle.getText());
        prod.setQuantite(Integer.parseInt(txtqte.getText()));
        prod.setPrix(Double.valueOf(txtprix.getText()));
        prod.setDateperemption((Date) datepro.getDayCellFactory());
        ProduitService.Ajout(prod);

    }
    public void initialize(){
        if(tableproduits!=null){
            columnId.setCellValueFactory(new PropertyValueFactory<>("idpro"));
            columnLibel.setCellValueFactory(new PropertyValueFactory<>("libelle"));
            columnqte.setCellValueFactory(new PropertyValueFactory<>("quantite"));
            columnprix.setCellValueFactory(new PropertyValueFactory<>("prix"));
            columnDate.setCellValueFactory(new PropertyValueFactory<>("dateperemption"));
        }
        afficherProduits();
    }
    public void afficherProduits(){
        List<Produit> listes=ProduitService.getAll();
        tableproduits.setItems(FXCollections.observableArrayList(listes));
    }
    @FXML
    public void handlister(){
        List<Produit> listes=ProduitService.getAll();
        if(listes!=null){
            tableproduits.setItems(FXCollections.observableArrayList(listes));
        }
    }
    @FXML
    public void Mod(){
        Produit selected=tableproduits.getSelectionModel().getSelectedItem();
        if(selected!=null){
            selected.setLibelle(txtlibelle.getText());
            selected.setQuantite(Integer.parseInt(txtqte.getText()));
            selected.setPrix(Double.valueOf(txtprix.getText()));
            selected.setDateperemption((Date) datepro.getDayCellFactory());
            ProduitService.modifiepro(selected);
            afficherProduits();
        }
    }

    public void supp(){
        Produit selected=tableproduits.getSelectionModel().getSelectedItem();
        if(selected!=null){
            ProduitService.supprimer(selected);
            afficherProduits();
        }
    }

}
