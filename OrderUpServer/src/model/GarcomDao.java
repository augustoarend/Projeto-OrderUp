package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.Administrador;
import com.example.orderup.modelDominio.Garcom;

/**
 * Executa operações de autenticação e gerenciamento dos garçons vinculados a um administrador.
 */
public class GarcomDao {

    private Connection conexao;

    public GarcomDao(Connection conexao) {
        this.conexao = conexao;
    }

    // Verifica as credenciais informadas consultando os registros correspondentes no banco de dados.
    public boolean login(String cpf, String senha) {

        String sql = "SELECT * FROM Garcom WHERE cpf = ? AND senha = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.err.println("Erro na tentativa de login do garçom: " + e.getMessage());
            return false;
        }
    }

    // Persiste um novo garçom associado ao administrador responsável.
    public boolean inserirGarcom(Garcom garcom) {
        String sql = "INSERT INTO Garcom (cpf, senha, nome, fk_Administrador_IdAdm) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, garcom.getCpf());
            stmt.setString(2, garcom.getSenha());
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

    // Consulta o nome do garçom associado ao CPF informado.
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

    // Retorna os garçons vinculados ao identificador do administrador informado.
    public List<Garcom> listarGarcons(int idAdmin) {
        String sql = "SELECT * FROM Garcom WHERE fk_Administrador_IdAdm = ? ORDER BY nome ASC";
        List<Garcom> listaGarcons = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idAdmin);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String cpf = rs.getString("cpf");
                    String nome = rs.getString("nome");
                    Garcom garcom = new Garcom(cpf, "", nome, null);
                    listaGarcons.add(garcom);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar garçons: " + e.getMessage());
        }

        return listaGarcons;
    }

    // Remove do banco o garçom identificado pelo CPF informado.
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

    // Atualiza os dados cadastrais do garçom recebido.
    public boolean atualizarGarcom(Garcom garcom) {
        String sql = "UPDATE Garcom SET nome = ?, senha = ? WHERE cpf = ?";
        boolean alterarSenha = garcom.getSenha() != null && !garcom.getSenha().trim().isEmpty(); // verifica se foi digitado alguma senha no campo

        if (alterarSenha) { // muda o comando sql se a senha nao for digitada
            sql = "UPDATE Garcom SET nome = ?, senha = ? WHERE cpf = ?";
        } else {
            sql = "UPDATE Garcom SET nome = ? WHERE cpf = ?";
        }

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, garcom.getNome());
            if (alterarSenha) {//caso a senha tenha sido digitada, o sql será diferente, alterando ou nao o campo da senha
                stmt.setString(2, garcom.getSenha());
                stmt.setString(3, garcom.getCpf());
            } else {
                stmt.setString(2, garcom.getCpf());
            }
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar garçom: " + e.getMessage());
            return false;
        }
    }

    // Consulta o administrador associado ao CPF do garçom informado.
    public int buscarIdAdminPorCpf(String cpf) {
        String sql = "SELECT fk_Administrador_IdAdm FROM Garcom WHERE cpf = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("fk_Administrador_IdAdm");
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar idAdmin do garçom: " + e.getMessage());
        }
        return -1;
    }
}
