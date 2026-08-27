package SourcePackages;

import java.sql.*;
        
public class JDBC {
    
    public static Connection connectionDatabase(){
    
        try {
            String url = "jdbc:sqlserver://localhost:1433;trustServerCertificate=true;databaseName=kaashiv_FoodApplication;encrypt=true";
            String userName = "kaashiv";
            String password = "kaashiv";
            
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(url, userName, password);
        } 
        catch (Exception e) {
            System.err.println(e.getMessage());
            return null;
        }
    }
}
