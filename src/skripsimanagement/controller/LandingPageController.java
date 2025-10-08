package skripsimanagement.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;

public class LandingPageController {

    @FXML
    private void handleMahasiswaRegister(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/skripsimanagement/view/registerMhs.fxml"));
            Scene scene = new Scene(loader.load());

            // Ambil Stage dari tombol yang diklik
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void handleMahasiswaLogin(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/skripsimanagement/view/loginMhs.fxml"));
            Scene scene = new Scene(loader.load());

            // Ambil Stage dari tombol yang diklik
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
