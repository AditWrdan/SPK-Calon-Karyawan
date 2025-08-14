package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DbConnection {
    Connection connection;
    
    public static Connection GetConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/spk"; 
            String user = "root";
            String password = ""; 
        
            Connection connection = DriverManager.getConnection(url, user, password);
        
            return connection;
        } catch (SQLException err) {
            JOptionPane.showMessageDialog(null, err);
            return null;
        }
    } 
}