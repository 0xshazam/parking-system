package com.example.parking;

import com.example.parking.dao.AdminDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController{
    @FXML
    private Button login;

    @FXML
    private Button close;

    @FXML
    private AnchorPane main_form;

    @FXML
    private PasswordField password;

    @FXML
    private TextField email;

    @FXML
    private Hyperlink forgotLink;

    private final AdminDAO adminDAO = new AdminDAO();
    private double x=0;
    private double y=0;
    private double x1=0;
    private double y1=0;

    public void close(ActionEvent event){
        System.exit(0);
    }

    public void login(){
        String eemail = email.getText().trim();
        String pass = password.getText().trim();

        if(eemail.isEmpty() || pass.isEmpty()){
            showAlert(Alert.AlertType.ERROR, "Error", "Please fill in both fields");
            return;
        }

        boolean isValid = adminDAO.validateAdmin(eemail,pass);
        String user = adminDAO.getUsernameByEmail(eemail);

        if(isValid){
            showAlert(Alert.AlertType.INFORMATION, "Login Success", "Welcome back "+user+" !");
            login.getScene().getWindow().hide();

            //switch to main dashbord
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("MainScreen.fxml"));
                Parent root = loader.load();

                DashboardController dash = loader.getController();
                dash.setName(user); //Pass the username

                Stage stage = new Stage();
                Scene scene = new Scene(root);

                root.setOnMousePressed((MouseEvent event) -> {
                    x = event.getSceneX();
                    y = event.getSceneY();
                });
                root.setOnMouseDragged((MouseEvent event) -> {
                    stage.setX(event.getScreenX() - x);
                    stage.setY(event.getScreenY() - y);
                    stage.setOpacity(.8);
                });

                stage.initStyle(StageStyle.TRANSPARENT);
                stage.getIcons().add(new Image(getClass().getResourceAsStream("/com/example/parking/images/icon.png")));
                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }


        }
        else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalide credentials. Try again");
        }

    }

    @FXML
    private void goToForgotPassword(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ForgotPasswordScreen.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            scene.setFill(javafx.scene.paint.Color.TRANSPARENT);

            // Drag functionality
            root.setOnMousePressed(event1 -> {
                x1 = event1.getSceneX();
                y1 = event1.getSceneY();
            });
            root.setOnMouseDragged(event1 -> {
                stage.setX(event1.getScreenX() - x1);
                stage.setY(event1.getScreenY() - y1);
                stage.setOpacity(.8);
            });

            stage.initStyle(javafx.stage.StageStyle.TRANSPARENT);
            stage.getIcons().add(new Image(getClass().getResourceAsStream("/com/example/parking/images/icon.png")));
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();

            // Optionally close current window (Login screen)
            ((Stage)((Node)event.getSource()).getScene().getWindow()).close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void showAlert(Alert.AlertType type, String title, String message){
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}