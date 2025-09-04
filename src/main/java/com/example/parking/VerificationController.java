package com.example.parking;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class VerificationController {

    @FXML
    private TextField codeField;

    @FXML
    private Button verifyButton, cancel1Button, close2;

    @FXML
    private Hyperlink resendLink;

    private double x=0;
    private double y=0;

    @FXML
    private void initialize() {
        verifyButton.setOnAction(e -> verifyCode());
        cancel1Button.setOnAction(e -> ((Stage) cancel1Button.getScene().getWindow()).close());
        resendLink.setOnAction(e -> resendVerificationCode());
    }

    public void close(ActionEvent event){
        System.exit(0);
    }

    private void verifyCode() {
        String inputCode = codeField.getText();
        if (inputCode.equals(ForgotPasswordController.getGeneratedCode())) {
            loadScene("NewPasswordScreen.fxml");
        } else {
            new Alert(Alert.AlertType.ERROR, "Invalid verification code", ButtonType.OK).showAndWait();
        }
    }

    private void resendVerificationCode() {
        String email = ForgotPasswordController.getUserEmail();

        if (email != null && !email.isEmpty()) {
            ForgotPasswordController.regenerateAndSendCode();
            new Alert(Alert.AlertType.INFORMATION, "Verification code resent to: " + email, ButtonType.OK).showAndWait();
        } else {
            new Alert(Alert.AlertType.ERROR, "Email not available to resend the code.", ButtonType.OK).showAndWait();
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
            ((Stage) verifyButton.getScene().getWindow()).close();

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

}
