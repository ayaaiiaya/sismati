/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package skripsimanagement.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import skripsimanagement.koneksi;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;


/**
 * FXML Controller class
 *
 * @author pnady
 */
public class LoginMhsController implements Initializable {
    @FXML private TextField nimField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;
    
    @FXML
    private void handleLogin(){
        String nim = nimField.getText();
        String password = passwordField.getText();
        
        if(nim.isEmpty()||password.isEmpty()){
            messageLabel.setText("Nim dan Password Harus Diisi !!");
            return;
        }
        
        try{
            Connection conn = koneksi.getKoneksi();
            String sql = "select*from mahasiswa where nim=? and password=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, nim);
            pst.setString(2, password);
            
            ResultSet rs = pst.executeQuery();
            if(rs.next()){
                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Login Berhasil !!");
                
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/skripsimanagement/view/dashboardMhs.fxml"));
                Scene scene = new Scene(loader.load());
                Stage stage = (Stage) nimField.getScene().getWindow();
                stage.setScene(scene);
            }else{
                messageLabel.setText("Login Gagal!!");
            }
            rs.close();
            pst.close();
        }catch(Exception e){
            messageLabel.setText("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
//    private void goToLanding(){
//        try{
//            FXMLLoader loader = new FXMLLoader(getClass().getResource("/skripsimanagement/view/landingPage.fxml"));
//            Scene scene = new Scene(loader.load());
//            Stage stage = (Stage) nimField.getScene().getWindow();
//            stage.setScene(scene);
//        }catch(Exception e){
//            messageLabel.setText("Error: " + e.getMessage());
//        }
//    }
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
