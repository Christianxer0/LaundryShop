import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Administrator
 */
public class DBConnection {
     
    private static final String DB_PATH = "C:/LaundryDB/LaundryTrack.accdb";
    private static final String URL = "jdbc:ucanaccess://" + DB_PATH;
    
    private static Connection conn = null;
    
    public static Connection getConnection() {
        try {
            
            if (conn == null || conn.isClosed()) {
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver"); 
                conn = DriverManager.getConnection(URL);
                conn.setAutoCommit(true);
                System.out.println("Connected to LaundryTrack.accdb - SUCCESS");
            }
            return conn;
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver Error: UCanAccess JAR files not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
