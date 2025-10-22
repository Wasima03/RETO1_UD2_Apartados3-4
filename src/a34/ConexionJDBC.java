package a34;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionJDBC {
	private static final String URL = "jdbc:mysql://localhost:3306/scott";
    private static final String USER = "root";
    private static final String PASSWORD = "root"; 

    public static Connection conectar() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado a la base de datos");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }

}
