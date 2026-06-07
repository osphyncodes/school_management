package toasts;

import javafx.animation.FadeTransition;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Toast {

    public static void show(Stage ownerStage, String message) {

        Popup popup = new Popup();

        Label label = new Label(message);
        label.setStyle(
                "-fx-background-color: black;" +
                        "-fx-text-fill: white;" +
                        "-fx-padding: 10 20 10 20;" +
                        "-fx-background-radius: 10;" +
                        "-fx-font-size: 14px;"
        );

        popup.getContent().add(label);

        popup.show(ownerStage);

        Scene scene = ownerStage.getScene();

        popup.setX(
                ownerStage.getX()
                        + (scene.getWidth() / 2)
                        - (label.getWidth() / 2)
        );

        popup.setY(
                ownerStage.getY()
                        + scene.getHeight()
                        - 100
        );

        FadeTransition fade = new FadeTransition(Duration.seconds(2), label);
        fade.setFromValue(1.0);
        fade.setToValue(0.0);

        fade.setOnFinished(e -> popup.hide());

        fade.play();
    }
}
