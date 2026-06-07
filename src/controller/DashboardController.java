package controller;


import dao.RegistrationDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.MyCourse;
import service.AuthService;
import sis.Main;
import util.Session;

public class DashboardController {
    @FXML private TableView<MyCourse> tableMyCourses;

    @FXML private TableColumn<MyCourse, String> colCode;
    @FXML private TableColumn<MyCourse, String> colName;
    @FXML private TableColumn<MyCourse, Integer> colCredits;

    RegistrationDAO dao = new RegistrationDAO();

    @FXML
    public void initialize(){

        colCode.setCellValueFactory(
                new PropertyValueFactory<>("code"));

        colName.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        colCredits.setCellValueFactory(
                new PropertyValueFactory<>("credits"));

        loadMyCourses();
    }

    public void loadMyCourses(){

        tableMyCourses.setItems(
                FXCollections.observableArrayList(
                        dao.getMyCourses(Session.userId)
                )
        );
    }
    
    @FXML
    public void openCourses(){
        Main.changeScene("course.fxml");
    }


    @FXML
    public void logout() {
        Session.userId = 0;
        Session.role = null;
        Main.changeScene("login.fxml");
    }

    @FXML
    public void goDashboard(){
        Main.changeScene("dashboard.fxml");
    }

    @FXML
    public void viewStudents(){
        System.out.println("Students clicked");
    }

    @FXML
    public void assignGrades(){
        System.out.println("Grades clicked");
    }
}
