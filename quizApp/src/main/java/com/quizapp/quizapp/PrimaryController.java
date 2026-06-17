package com.quizapp.quizapp;

import com.ntko.utils.MyAlertSingleton;
import com.ntko.utils.themes.ThemeTypes;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;


public class PrimaryController implements Initializable{
    @FXML private ComboBox<ThemeTypes> cbThemes;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.cbThemes.setItems(FXCollections.observableArrayList(ThemeTypes.values())); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void tracNghiem(ActionEvent e){
        MyAlertSingleton.getInstance().showMgs("[TracNghiem] Comming soon...");
    }
    
    public void luyenTap (ActionEvent e){
        MyAlertSingleton.getInstance().showMgs("[LuyenTap] Comming soon...");        
    }
    
    public void luyenThi (ActionEvent e){
        MyAlertSingleton.getInstance().showMgs("[LuyenThi] Comming soon...");        
    }
    
    public void changeType(ActionEvent e){
        
        switch(this.cbThemes.getSelectionModel().getSelectedItem()){
                case DARK:
                    App.class.getResource("Dark.css").toExternalForm();
                    break;
                
                case LIGHT:
                    App.class.getResource("Dark.css").toExternalForm();
                    break;
                    
                default:
                    App.class.getResource("Dark.css").toExternalForm();
                    break;
        }
    }
}

