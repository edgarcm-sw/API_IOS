package org.lasalle.connection;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author edgar
 */
public class ConnectionMysql {
    Connection conn;
    
    // Método para establecer conexión con MySql
    public Connection open() {
        // Declaramos variables para credenciales
        String user = "root";
        String password = "root";
        
        String dbName = "Autos";
        String url = "jdbc:mysql://127.0.0.1:3306/" + dbName;
        String parametros = "?useSSL=false&useUnicode=true&characterEncoding=utf-8";
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url + parametros, user, password);
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void close() {
        if (conn != null) {
            try {
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
