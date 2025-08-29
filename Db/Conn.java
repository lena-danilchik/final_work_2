package Db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static Db.ConnectData.*;

public class Conn {
    private Connection connect;

    static Connection connect() throws ClassNotFoundException, SQLException {
        Class.forName(DRIVER);
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }
}
