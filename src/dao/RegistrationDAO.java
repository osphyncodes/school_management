package dao;

import model.MyCourse;
import util.Session;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {

    public List<MyCourse> getMyCourses(int studentId){

        List<MyCourse> list = new ArrayList<>();

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "SELECT c.course_code, c.course_name, c.credits " +
                            "FROM registrations r " +
                            "JOIN courses c ON r.course_id = c.id " +
                            "WHERE r.student_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                list.add(
                        new MyCourse(
                                rs.getString("course_code"),
                                rs.getString("course_name"),
                                rs.getInt("credits")
                        )
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
}