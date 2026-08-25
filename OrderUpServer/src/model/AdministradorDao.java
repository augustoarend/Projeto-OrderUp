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

    public boolean login(String email, String senha) {
        String sql = "SELECT * FROM Administrador WHERE email = ? AND senha = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, gerarHash(senha));

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.err.println("Erro na tentativa de login: " + e.getMessage());
            return false;
        }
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

    // READ - Buscar todos os administradores
    public java.util.List<Administrador> listarTodos() {
        String sql = "SELECT * FROM Administrador";
        java.util.List<Administrador> lista = new java.util.ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Administrador admin = new Administrador();
                admin.setId(rs.getInt("id")); // Certifique-se de que sua classe Administrador tem setId/getId
                admin.setEmail(rs.getString("email"));
                // Geralmente não listamos ou populamos a senha por segurança, mas o objeto fica disponível
                lista.add(admin);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar administradores: " + e.getMessage());
        }
        return lista;
    }

    // READ - Buscar apenas um administrador pelo ID
    public Administrador buscarPorId(int id) {
        String sql = "SELECT * FROM Administrador WHERE id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Administrador admin = new Administrador();
                    admin.setId(rs.getInt("id"));
                    admin.setEmail(rs.getString("email"));
                    return admin;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar administrador por ID: " + e.getMessage());
        }
        return null; // Retorna null se não encontrar nenhum
    }

    // UPDATE - Atualizar o email e/ou a senha (com hash) de um administrador existente
    public boolean atualizarAdministrador(Administrador admin) {
        String sql = "UPDATE Administrador SET email = ?, senha = ? WHERE id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, admin.getEmail());
            stmt.setString(2, gerarHash(admin.getSenha())); // Aplica o hash na nova senha informada
            stmt.setInt(3, admin.getId());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0; // Retorna true se alterou com sucesso

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar administrador: " + e.getMessage());
            return false;
        }
    }

    // DELETE - Deletar um administrador pelo ID
    public boolean deletarAdministrador(int id) {
        String sql = "DELETE FROM Adminstrador WHERE id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0; // Retorna true se deletou com sucesso

        } catch (SQLException e) {
            System.err.println("Erro ao deletar administrador: " + e.getMessage());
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
