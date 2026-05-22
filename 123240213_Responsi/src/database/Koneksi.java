package database;

import java.sql.*;
import java.util.ArrayList;

public class Koneksi {
    
    private static String jdbc_driver = "com.mysql.cj.jdbc.Driver";
    private static String nama_db = "karyawan_db";
    private static String url_db = "jdbc:mysql://localhost::3306/" + nama_db;
    private static String username_db = "root";
    private static String pass_db = "";
    
    static Connection conn;
    
    public static Connection getConnection()
    {
        try 
        {
            System.out.println(url_db);
            Class.forName(jdbc_driver);
            
            conn = DriverManager.getConnection(url_db, username_db, pass_db);
            System.out.println("Connection succes");
        }
        catch(ClassNotFoundException | SQLException e)
        {
            System.out.println("Connection failed: " + e.getLocalizedMessage());
        }
        
        return conn;
    }
}
