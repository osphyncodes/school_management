package controller;


import dao.CourseDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Course;
import service.AuthService;
import service.CourseService;
import sis.Main;
import toasts.Toast;
import util.Session;

public class CourseController {

    @FXML
    private TableView<Course> tableCourses;

    @FXML
    private TableColumn<Course,String> colCode;

    @FXML
    private TableColumn<Course,String> colName;

    @FXML
    private TableColumn<Course,Integer> colCredits;

    CourseDAO dao = new CourseDAO();

    @FXML
    public void initialize(){

        colCode.setCellValueFactory(
                new PropertyValueFactory<>("code"));

        colName.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        colCredits.setCellValueFactory(
                new PropertyValueFactory<>("credits"));

        tableCourses.setItems(
                FXCollections.observableArrayList(
                        dao.getAllCourses()
                )
        );
    }

    @FXML
    public void registerCourse(){

        Course selected =
                tableCourses.getSelectionModel()
                        .getSelectedItem();

        if(selected == null){
            System.out.println("Select a course");
            Toast.show(Main.stage, "Select a course");
            return;
        }

        if(dao.alreadyRegistered(
                Session.userId,
                selected.getId())){

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText(
                    "You are already registered for "
                            + selected.getCode()
            );
            alert.showAndWait();

            return;
        }

        dao.registerCourse(
                Session.userId,
                selected.getId()
        );

        System.out.println("Registered Successfully");
        Toast.show(Main.stage, "Registered Successfully");
    }

    @FXML
    public void goBack(){
        Main.changeScene("dashboard.fxml");
    }

}
