//begin imports
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class studentMgmtDatabaseConn {

    final static String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";

    // Port  3307
    final static String DB_URL = "jdbc:mysql://localhost:3307/student_mgmt_sadia";

    // MySQL username
    final static String USER = "root";

    // Your MySQL password
    final static String PASSWORD = "Tanish@1127";

    public static Connection connection() {

        try {
            Class.forName(JDBC_DRIVER);

            Connection conn = DriverManager.getConnection(
                    DB_URL,
                    USER,
                    PASSWORD
            );

            return conn;
        }

        catch(ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null,e);
            return null;
        }
    }
}