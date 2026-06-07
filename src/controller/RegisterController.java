package controller;


import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import service.AuthService;
import sis.Main;

public class RegisterController {
    @FXML TextField username;
    @FXML PasswordField password;

    AuthService service = new AuthService();

    @FXML
    public void register(){
        service.register(username.getText(), password.getText());
        Main.changeScene("login.fxml");
    }

    @FXML
    public void goLogin(){
        Main.changeScene("login.fxml");
    }
}
