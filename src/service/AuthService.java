package service;

import dao.UserDAO;

public class AuthService {
    private  final UserDAO dao = new UserDAO();

    public boolean login(String u, String p){
        return dao.login(u, p);
    }

    public  void  register(String u, String p){
        dao.register(u, p, "student");
    }
}
