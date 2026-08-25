package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.Administrador;
import com.example.orderup.modelDominio.Garcom;

public class GarcomDao {

    private Connection conexao;

    public GarcomDao(Connection conexao) {
        this.conexao = conexao;
    }

    public boolean login(String cpf, String senha) {
//        String senhaHash = gerarHash(senha);
//        System.out.println("--- DEBUG LOGIN ---");
//        System.out.println("CPF recebido: [" + cpf + "]");
//        System.out.println("Senha pura recebida: [" + senha + "]");
//        System.out.println("Hash gerado: [" + senhaHash + "]");

        String sql = "SELECT * FROM Garcom WHERE cpf = ? AND senha = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            stmt.setString(2, gerarHash(senha));

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.err.println("Erro na tentativa de login do garçom: " + e.getMessage());
            return false;
        }
    }

    public boolean inserirGarcom(Garcom garcom) {
        String sql = "INSERT INTO Garcom (cpf, senha, nome, fk_Administrador_IdAdm) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, garcom.getCpf());
            stmt.setString(2, gerarHash(garcom.getSenha()));
            stmt.setString(3, garcom.getNome());

            if (garcom.getAdministrador() != null) {
                stmt.setInt(4, garcom.getAdministrador().getId());
            } else {
                stmt.setNull(4, java.sql.Types.INTEGER);
            }

            stmt.execute();
            return true;

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar garçom: " + e.getMessage());
            return false;
        }
    }

    public String buscarNomePorCpf(String cpf) {
        String sql = "SELECT nome FROM Garcom WHERE cpf = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("nome");
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar nome do garçom: " + e.getMessage());
        }

        return null;
    }

    public List<Garcom> listarGarcons() {
        String sql = "SELECT * FROM Garcom ORDER BY nome ASC";
        List<Garcom> listaGarcons = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String cpf = rs.getString("cpf");
                String senha = rs.getString("senha");
                String nome = rs.getString("nome");
                int idAdm = rs.getInt("fk_Administrador_IdAdm");

                Administrador admin = new Administrador();
                admin.setIdAdm(idAdm);

                Garcom garcom = new Garcom(cpf, senha, nome, admin);
                listaGarcons.add(garcom);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar garçons: " + e.getMessage());
        }

        return listaGarcons;
    }

    public boolean excluirGarcom(String cpf) {
        String sql = "DELETE FROM Garcom WHERE cpf = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao excluir garçom: " + e.getMessage());
            return false;
        }
    }
    public boolean atualizarGarcom(Garcom garcom) {
    String sql = "UPDATE Garcom SET nome = ?, senha = ? WHERE cpf = ?";

    try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
        stmt.setString(1, garcom.getNome());
        stmt.setString(2, gerarHash(garcom.getSenha()));
        stmt.setString(3, garcom.getCpf());

        int linhasAfetadas = stmt.executeUpdate();
        return linhasAfetadas > 0;

    } catch (SQLException e) {
        System.err.println("Erro ao atualizar garçom: " + e.getMessage());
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
