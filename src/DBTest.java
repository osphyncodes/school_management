import dao.DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;


public class DBTest {
    public static void main(String[] args) {

            System.out.println(DBConnection.getConnection());
    }
}