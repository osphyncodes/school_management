package sis;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application{

    public static  Stage stage;

    @Override
    public void start(Stage primaryStage) throws Exception{
        stage = primaryStage;

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
        Scene scene = new Scene(loader.load(), 800, 500);

        stage.setScene(scene);
        stage.setTitle("University SIS");
        stage.setMinWidth(800);
        stage.setMinHeight(500);
        stage.setOnCloseRequest(event -> {
            event.consume(); // Cancel close

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Exit");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to exit?");

            if (alert.showAndWait().get() == ButtonType.OK) {
                stage.close();
            }
        });
        stage.setMaximized(true);
        stage.show();
    }

    public static void changeScene(String fxml){
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("/" + fxml));
            stage.setScene(new Scene(loader.load(),800, 500));
            stage.setMinWidth(800);
            stage.setMinHeight(500);
            stage.centerOnScreen();
            stage.setMaximized(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}