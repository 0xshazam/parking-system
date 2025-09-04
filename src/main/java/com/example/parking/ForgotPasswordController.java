package com.example.parking;

import com.example.parking.model.EmailSender;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.io.IOException;

public class ForgotPasswordController {

    @FXML
    private TextField emailField;
    @FXML
    private Button sendButton, cancleButton, close1;

    private static String generatedCode;
    private static String userEmail;

    private double x=0;
    private double y=0;

    @FXML
    private void initialize() {
        sendButton.setOnAction(e -> sendCode());
        cancleButton.setOnAction(e -> ((Stage) cancleButton.getScene().getWindow()).close());
    }

    public void close(ActionEvent event){
        System.exit(0);
    }

    private void sendCode() {
        userEmail = emailField.getText();
        if (userEmail.isEmpty()) {
            showAlert("Please enter your email");
            return;
        }

        generatedCode = String.valueOf((int)(Math.random() * 900000 + 100000)); // 6-digit code

        boolean success = EmailSender.sendVerificationCode(userEmail, generatedCode);
        if (success) {
            loadScene("VerificationScreen.fxml");
        } else {
            showAlert("Failed to send verification email. Please try again.");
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
            ((Stage) sendButton.getScene().getWindow()).close();

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


    private void showAlert(String message) {
        new Alert(Alert.AlertType.ERROR, message, ButtonType.OK).showAndWait();
    }

    public static String getGeneratedCode() {
        return generatedCode;
    }

    public static String getUserEmail() {
        return userEmail;
    }

    public static void regenerateAndSendCode() {
        if (userEmail == null || userEmail.isEmpty()) return;

        generatedCode = String.valueOf((int)(Math.random() * 900000 + 100000)); // 6-digit code
        EmailSender.sendVerificationCode(userEmail, generatedCode);
    }
}