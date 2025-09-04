package com.example.parking;

import com.example.parking.dao.AdminDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.io.IOException;

public class NewPasswordController {

    @FXML
    private PasswordField newPassField, confirmPassField;
    @FXML
    private Button updateButton, cancel2Button, close3;

    private double x=0;
    private double y=0;

    @FXML
    private void initialize() {
        updateButton.setOnAction(e -> updatePassword());
        cancel2Button.setOnAction(e -> ((Stage) cancel2Button.getScene().getWindow()).close());
    }

    public void close(ActionEvent event){
        System.exit(0);
    }

    private void updatePassword() {
        String newPass = newPassField.getText();
        String confirmPass = confirmPassField.getText();

        if (newPass.isEmpty() || confirmPass.isEmpty()) {
            showAlert("Please fill in all fields");
            return;
        }

        if (!newPass.equals(confirmPass)) {
            showAlert("Passwords do not match");
            return;
        }

        AdminDAO dao = new AdminDAO();
        boolean updated = dao.updateAdminPassword(ForgotPasswordController.getUserEmail(), newPass);

        if (updated) {
            loadScene("SuccessScreen.fxml");
        } else {
            showAlert("Failed to update password");
        }
    }

    private void loadScene(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();

            Stage stage = new Stage();
            Scene scene = new Scene(root);
            scene.setFill(javafx.scene.paint.Color.TRANSPARENT);

            root.setOnMousePressed(event -> {
                x = event.getSceneX();
                y = event.getSceneY();
            });
            root.setOnMouseDragged(event -> {
                stage.setX(event.getScreenX() - x);
                stage.setY(event.getScreenY() - y);
                stage.setOpacity(.8);
            });

            stage.initStyle(javafx.stage.StageStyle.TRANSPARENT);
            stage.getIcons().add(new Image(getClass().getResourceAsStream("/com/example/parking/images/icon.png")));
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();

            // Close the current forgot password screen
            ((Stage) updateButton.getScene().getWindow()).close();

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


    private void showAlert(String message) {
        new Alert(Alert.AlertType.ERROR, message, ButtonType.OK).showAndWait();
    }
}
