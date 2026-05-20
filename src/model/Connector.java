package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Lenovo
 */
public class Connector {
    private static final String jdbc_driver = "com.mysql.cj.jdbc.Driver";
    private static final String nama_db = "movie_db";
    private static final String url_db = "jdbc:mysql://localhost:3306/" + nama_db;
    private static final String username_db = "root";
    private static final String password_db = "";
    
    static Connection conn;
    
    public static Connection connect() throws SQLException, ClassNotFoundException{
        Class.forName(jdbc_driver);
        conn = DriverManager.getConnection(url_db, username_db, password_db);
        System.out.println("MySQL Connected!");
        return conn;
    }
    
}
