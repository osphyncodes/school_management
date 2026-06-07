package service;

import dao.CourseDAO;

public class CourseService {

    CourseDAO dao = new CourseDAO();

    public void register(int studentId, int courseId){
        dao.registerCourse(studentId, courseId);
    }
}
