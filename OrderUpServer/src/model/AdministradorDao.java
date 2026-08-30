package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.example.orderup.modelDominio.Administrador;

public class AdministradorDao {
    
    private Connection conexao;

    public AdministradorDao(Connection conexao) {
        this.conexao = conexao;
    }

    public Administrador login(String email, String senha) {
        String sql = "SELECT * FROM Administrador WHERE email = ? AND senha = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, gerarHash(senha));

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

    public boolean inserirAdministrador(Administrador admin) {
        String sql = "INSERT INTO Administrador (email, senha) VALUES (?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, admin.getEmail());
            stmt.setString(2, gerarHash(admin.getSenha()));

            stmt.execute();
            return true; 
            
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar administrador: " + e.getMessage());
            return false;
        }
    }
    
    private String gerarHash(String senha) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] messageDigest = md.digest(senha.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                hexString.append(String.format("%02x", 0xFF & b));
            }
            return hexString.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}