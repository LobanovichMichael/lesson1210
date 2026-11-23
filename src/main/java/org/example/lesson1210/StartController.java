package org.example.lesson1210;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class StartController {

    @FXML
    protected void exit() {
        System.exit(0);
    }

    @FXML
    protected void startGame(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(StartController.class.getResource("game-view.fxml"));
            Parent root = fxmlLoader.load();
            Button button = (Button) event.getSource();
            Scene scene = button.getScene();
            Stage stage = (Stage)scene.getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            System.out.println("Не удалось начать игру");
        }
    }
}
