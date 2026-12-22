package com.sms.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = System.getenv("DB_URL");
    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

 
    public static Connection getConnection(){
        Connection connect = null;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connect = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully.");
        } catch (ClassNotFoundException e) {

            System.out.println("Oracle JDBC Driver Not Found.");
            
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        catch(SQLException e){
            
            System.out.println("Database Connection Failed.");
            e.printStackTrace();

            System.out.println(e.getMessage());
            
        }

        return connect;
    }
}