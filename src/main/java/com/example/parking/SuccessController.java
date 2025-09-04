package com.example.parking;

import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.StrokeLineCap;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SuccessController {

    @FXML
    private Button returnToLoginBtn;

    @FXML
    private AnchorPane animationPane;

    @FXML
    private void initialize() {
        returnToLoginBtn.setOnAction(e -> returnToLogin());
        drawCheckmarkAnimation();
    }

    private void returnToLogin() {
        try {
            Stage stage = (Stage) returnToLoginBtn.getScene().getWindow();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("LoginScreen.fxml"))));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void drawCheckmarkAnimation() {
        // Create a checkmark Path
        Path checkmark = new Path();
        MoveTo move = new MoveTo(135, 45); // Adjust coordinates to match your circle
        LineTo line1 = new LineTo(148, 58);
        LineTo line2 = new LineTo(170, 35);
        checkmark.getElements().addAll(move, line1, line2);

        checkmark.setStroke(Color.WHITE);
        checkmark.setStrokeWidth(4);
        checkmark.setStrokeLineCap(StrokeLineCap.ROUND);
        checkmark.setFill(null);

        // Add dash animation
        double length = 60; // Approximate length
        checkmark.getStrokeDashArray().addAll(length);
        checkmark.setStrokeDashOffset(length);

        animationPane.getChildren().add(checkmark);

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(0.5),
                        new KeyValue(checkmark.strokeDashOffsetProperty(), 0, Interpolator.EASE_BOTH)
                )
        );
        timeline.setDelay(Duration.seconds(0.3));
        timeline.play();
    }

}