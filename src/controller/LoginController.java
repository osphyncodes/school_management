package controller;


import sis.Main;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import service.AuthService;
import toasts.Toast;

public class LoginController {
    @FXML TextField username;
    @FXML PasswordField password;

    AuthService service = new AuthService();

    @FXML
    public void login(){
        if(service.login(username.getText(), password.getText())){
            Main.changeScene("dashboard.fxml");
        }else {
            System.out.println("Invalid login");
            Toast.show(Main.stage, "Invalid Login");
        }
    }

    @FXML
    public void goRegister() {
        Main.changeScene("register.fxml");
    }
}
