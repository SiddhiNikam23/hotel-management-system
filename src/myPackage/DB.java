package myPackage;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB {

    static Connection conn;

    public static Connection connect(String dbName) {

        try {

            String url = "jdbc:mysql://localhost:3306/hotel_db";
            String user = "root";
            String password = "1234";

            conn = DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}