package factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    private static Connection con;
    
    public static Connection getConexao() {
        try {
            if (con == null || con.isClosed()) {
                String url = "jdbc:mysql://localhost:3306/orderup?useTimezone=true&serverTimezone=America/Sao_Paulo";
                String usuario = "root";
                String senha = "";
                
                con = DriverManager.getConnection(url, usuario, senha);
            }
            return con;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}