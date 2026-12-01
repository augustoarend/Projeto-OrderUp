package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.Categoria;

/**
 * Executa operações de cadastro, consulta, atualização e exclusão de categorias no banco de dados.
 */
public class CategoriaDao {

    private Connection conexao;

    public CategoriaDao(Connection conexao) {
        this.conexao = conexao;
    }

    // Cadastra uma categoria no banco de dados.
    public boolean inserirCategoria(Categoria categoria) {
        String sql = "INSERT INTO Categoria (NomeCategoria, fk_Administrador_IdAdm) VALUES (?, ?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, categoria.getNomeCategoria());
            stmt.setInt(2, categoria.getAdministrador().getId());
            stmt.execute();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar categoria: " + e.getMessage());
            return false;
        }
    }

    // Retorna as categorias pertencentes ao administrador informado.
    public List<Categoria> listarCategorias(int idAdmin) {
        String sql = "SELECT * FROM Categoria WHERE fk_Administrador_IdAdm = ? ORDER BY nomeCategoria ASC";
        List<Categoria> listaCategorias = new ArrayList<>();
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idAdmin);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idCategoria = rs.getInt("idCategoria");
                    String nomeCategoria = rs.getString("nomeCategoria");
                    Categoria categoria = new Categoria(nomeCategoria, idCategoria);
                    listaCategorias.add(categoria);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar categorias: " + e.getMessage());
        }
        return listaCategorias;
    }

    // Remove a categoria identificada, conforme as regras de relacionamento do banco.
    public boolean excluirCategoria(int idCategoria) {
        String sql = "DELETE FROM Categoria WHERE idCategoria = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idCategoria);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao excluir categoria: " + e.getMessage());
            return false;
        }
    }

    // Atualiza os dados da categoria recebida.
    public boolean atualizarCategoria(Categoria categoria) {
        String sql = "UPDATE Categoria SET NomeCategoria = ? WHERE idCategoria = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, categoria.getNomeCategoria());
            stmt.setInt(2, categoria.getIdCategoria());
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar categoria: " + e.getMessage());
            return false;
        }
    }
}
