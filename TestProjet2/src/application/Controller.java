package application;

import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;
import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {

    @FXML
    private ImageView background;

    @FXML
    private ImageView myImage;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        // --- Adapter le background au fullscreen ---
        AnchorPane pane = (AnchorPane) background.getParent();
        background.fitWidthProperty().bind(pane.widthProperty());
        background.fitHeightProperty().bind(pane.heightProperty());


        // --- Centrer le personnage au lancement ---
        pane.widthProperty().addListener((obs, oldVal, newVal) -> centerImage(pane));
        pane.heightProperty().addListener((obs, oldVal, newVal) -> centerImage(pane));

        // Centrage initial
        centerImage(pane);


        // --- Animation du personnage ---
        TranslateTransition t = new TranslateTransition(Duration.seconds(0.5), myImage);
        t.setByX(100);
        t.setAutoReverse(true);
        t.setCycleCount(TranslateTransition.INDEFINITE);
        t.play();
    }


    // --- Méthode simple pour centrer l'image ---
    private void centerImage(AnchorPane pane) {
        double centerX = (pane.getWidth() - myImage.getFitWidth()) / 2;
        double centerY = (pane.getHeight() - myImage.getFitHeight()) / 2;

        myImage.setLayoutX(centerX);
        myImage.setLayoutY(centerY);
    }
}

////
////
//package application;
//
//import javafx.animation.TranslateTransition;
//import javafx.fxml.FXML;
//import javafx.fxml.Initializable;
//import javafx.scene.image.ImageView;
//import javafx.scene.layout.AnchorPane;
//import javafx.util.Duration;
//import java.net.URL;
//import java.util.ResourceBundle;
//
//public class Controller implements Initializable {
//
//    @FXML
//    private ImageView background;
//
//    @FXML
//    private ImageView myImage;
//
//    @Override
//    public void initialize(URL url, ResourceBundle rb) {
//
//        // --- Adapter le background au fullscreen ---
//        AnchorPane pane = (AnchorPane) background.getParent();
//        background.fitWidthProperty().bind(pane.widthProperty());
//        background.fitHeightProperty().bind(pane.heightProperty());
//
//
//        // --- Animation du personnage ---
//        TranslateTransition t = new TranslateTransition(Duration.seconds(0.5), myImage);
//        t.setByX(100);
//        t.setAutoReverse(true);
//        t.setCycleCount(TranslateTransition.INDEFINITE);
//        t.play();
//    }
//}
//
