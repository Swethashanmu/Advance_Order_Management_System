package repository;

import java.sql.Connection;
import java.sql.DriverManager;
public class Dbconnection {
    private static final String URL="jdbc:postgresql://localhost:5432/postgres";
    private static final String NAME="postgres";
    private static final String PASSWORD="zoho";
    private Connection connect ;
    public Connection getConnect() {
        return connect;
    }
    private Dbconnection() {
        try {
            Class.forName("org.postgresql.Driver");
            connect = DriverManager.getConnection(URL, NAME, PASSWORD);
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
    private static Dbconnection connection=null;
    public static Dbconnection getConnection() {
        if(connection==null){
            connection = new Dbconnection();
        }
        return connection;
    }
}
