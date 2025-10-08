/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package skripsimanagement.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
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
public class RegisterMhsController implements Initializable {
    @FXML private TextField nimField;
    @FXML private TextField namaField;
    @FXML private TextField angkatanField;
    @FXML private TextField prodiField;
    @FXML private TextField passwordField;
    @FXML private Label messageLabel;
    
    @FXML
    private void handleRegisterMhs(){
        System.out.println("Register button clicked");
        System.out.println("nimField = " + nimField);
        String nim = nimField.getText();
        String nama = namaField.getText();
        String prodi = prodiField.getText();
        String angkatan = angkatanField.getText();
        String password = passwordField.getText();
        
        if(nim.isEmpty()||nama.isEmpty()||angkatan.isEmpty()||prodi.isEmpty()||password.isEmpty()){
            messageLabel.setText("Semua Field Harus Diisi !!");
            return;
        }
        
        try{
            Connection conn = koneksi.getKoneksi();
            String sql = "insert into mahasiswa(nim, nama, prodi, angkatan, password) values (?,?,?,?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, nim);
            pst.setString(2, nama);
            pst.setString(3, prodi);
            pst.setString(4, angkatan);
            pst.setString(5, password);
            
            int rows = pst.executeUpdate();
            if(rows > 0){
                messageLabel.setStyle("-fx-text-fill: broken-white;");
                messageLabel.setText("Registrasi Berhasil !!");
            }else{
                messageLabel.setText("Registrasi Gagal !!");
            }
        }catch(SQLException e){
            if(e.getErrorCode() == 1062){
                messageLabel.setText("Nim Sudah Terdaftar");
            }else{
                messageLabel.setText("Error: " + e.getMessage());
            }
        }
    }
    @FXML
    private void goToLogin(){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/skripsimanagement/view/loginMhs.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) nimField.getScene().getWindow();
            stage.setScene(scene);
        }catch(Exception e){
            messageLabel.setText("Error: " + e.getMessage());
        }
    }
    
   @FXML
   private void goToLandingPage(){
       try{
       FXMLLoader loader = new FXMLLoader(getClass().getResource("/skripsimanagement/view/landingPage.fxml"));
       Scene scene = new Scene(loader.load());
       Stage stage = (Stage) nimField.getScene().getWindow();
            stage.setScene(scene);
        }catch(Exception e){
            messageLabel.setText("Error: " + e.getMessage());
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
