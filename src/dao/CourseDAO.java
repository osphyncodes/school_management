package dao;

import model.Course;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    public List<Course> getAllCourses() {

        List<Course> courses = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM courses";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                courses.add(
                        new Course(
                                rs.getInt("id"),
                                rs.getString("course_code"),
                                rs.getString("course_name"),
                                rs.getInt("credits")
                        )
                );
            }

        } catch (Exception e){
            e.printStackTrace();
        }

        return courses;
    }
    public void registerCourse(int studentId, int courseId){
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO registrations(student_id, course_id) VALUES(?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            ps.executeUpdate();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public boolean alreadyRegistered(int studentId, int courseId){

        try{
            Connection conn = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM registrations " +
                            "WHERE student_id=? AND course_id=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }
}
