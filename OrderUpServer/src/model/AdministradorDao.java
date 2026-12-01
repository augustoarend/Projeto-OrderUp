package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.example.orderup.modelDominio.Administrador;

/**
 * Executa operações de persistência e autenticação dos administradores no banco de dados.
 */
public class AdministradorDao {
    
    private Connection conexao;

    public AdministradorDao(Connection conexao) {
        this.conexao = conexao;
    }

    // Verifica as credenciais informadas consultando os registros correspondentes no banco de dados.
    public Administrador login(String email, String senha) {
        String sql = "SELECT * FROM Administrador WHERE email = ? AND senha = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if(rs.next()){
                Administrador admin = new Administrador();
                admin.setId(rs.getInt("id"));
                admin.setEmail(rs.getString("email"));
                return admin;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erro na tentativa de login: " + e.getMessage());
        }
        return null;
    }

    // Cadastra um novo administrador no banco de dados.
    public boolean inserirAdministrador(Administrador admin) {
        String sql = "INSERT INTO Administrador (email, senha) VALUES (?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, admin.getEmail());
            stmt.setString(2, admin.getSenha());

            stmt.execute();
            return true; 
            
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar administrador: " + e.getMessage());
            return false;
        }
    }
    
}