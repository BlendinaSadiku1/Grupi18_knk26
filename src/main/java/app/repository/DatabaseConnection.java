package app.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DatabaseConnection {

    private static Connection connection;
    private static final String URL="jdbc:mysql://localhost:3306/football_results_db";
    private static final String USER="root";
    private static final String PASSWORD="";

    private static Connection initConection(){
        try{
            return DriverManager.getConnection(URL,USER,PASSWORD);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public static Connection getConnection(){
        if(connection ==null){
            connection=initConection();
        }
        return connection;
    }
}



