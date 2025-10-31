/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.una.githubclient.Ui;

import com.una.githubclient.Domain.LenguageModel;
import com.una.githubclient.Domain.RepositoryModel;
import com.una.githubclient.Service.ApiManage;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;

/**
 * FXML Controller class
 *
 * @author Axton Urbina
 */
public class DataInterfaceController implements Initializable {

    @FXML
    private TextField BuscarTxt;
    @FXML
    private Button BuscarBtn;
    @FXML
    private TextField NombreTxt;
    @FXML
    private TextField BioTxt;
    @FXML
    private TextField UbicacionTxt;
    @FXML
    private TextField BlogTxt;
    private TextField NombreRepoTxt;
    private TextField DescripcionTxt;
    private TextField EstrellasTxt;
    private TextField ForksTxt;
    private TextField UltActuTxt;
    @FXML
    private TextField SeguidoresTxt;
    @FXML
    private TextField SeguidosTxt;
    @FXML
    private TextField fechaTxt;
    @FXML
    private ImageView avatarImg;
    @FXML
    private TableView<LenguageModel> LenguajesTv;
  
    
    @FXML
    private TableView<RepositoryModel> RepoTv;
    @FXML
    private TableColumn<?, ?> nombreColumna;
    @FXML
    private TableColumn<?, ?> descripcionColumna;
    @FXML
    private TableColumn<?, ?> estrellasColumna;
    @FXML
    private TableColumn<?, ?> forksColumna;
    @FXML
    private TableColumn<?, ?> ultActuColumna;
    @FXML
    private TableColumn<?, ?> LenguajeCol;
    @FXML
    private TableColumn<?, ?> PorcentajeCol;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (RepoTv != null) {
        nombreColumna.setCellValueFactory(new PropertyValueFactory<>("name"));
        descripcionColumna.setCellValueFactory(new PropertyValueFactory<>("description"));
        estrellasColumna.setCellValueFactory(new PropertyValueFactory<>("starCount"));   // Asumiendo que el getter es getStarCount()
        forksColumna.setCellValueFactory(new PropertyValueFactory<>("forkCount"));   // Asumiendo que el getter es getForkCount()
        ultActuColumna.setCellValueFactory(new PropertyValueFactory<>("updatedAt"));
        }
        
        if (LenguajesTv != null) {
            LenguajeCol.setCellValueFactory(new PropertyValueFactory<>("lenguage"));
            PorcentajeCol.setCellValueFactory(new PropertyValueFactory<>("percent"));
        }
        
        
    }    

    @FXML
    private void BtnClick(ActionEvent event) {
        ApiManage apiManage = new ApiManage();
        
        apiManage.showGitHubDataUser(BuscarTxt, NombreTxt, BioTxt, SeguidoresTxt, SeguidosTxt, UbicacionTxt, BlogTxt, fechaTxt, avatarImg);
        apiManage.showRepositoriesData(BuscarTxt, RepoTv, LenguajesTv);
    }
    
}
