import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    //Settingan Laragon
    private static final String URL = "jdbc:mysql://localhost:3306/db_apotek";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() {
        Connection conn = null;
        try{
            //Register Driver mySQL (poin 2H)
            Class.forName ("com.mysql.cj.jdbc.Driver");

            //Connect ke DB
            conn = DriverManager.getConnection(URL, USER, PASS);
        
        } catch (ClassNotFoundException | SQLException e) {
            //Exception Handling (poin 2F)
            System.out.println("Koneksi Gagal : " + e.getMessage());
        }
        return conn;
    }
}
