package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.Produto;

/**
 * Executa operações de cadastro, consulta, atualização e exclusão de produtos no banco de dados.
 */
public class ProdutoDao {

    private Connection conexao;

    public ProdutoDao(Connection conexao) {
        this.conexao = conexao;
    }

    // Cadastra um produto, incluindo seus dados e imagem quando fornecidos.
    public boolean inserirProduto(Produto produto) {
        String sql = "INSERT INTO Produto (Nome, Descricao, fk_Categoria_idCategoria, Valor, Imagem, fk_Administrador_IdAdm) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setInt(3, produto.getFk_Categoria_idCategoria());
            stmt.setDouble(4, produto.getValor());
            stmt.setBytes(5, produto.getImagem());

            if (produto.getAdministrador() != null) {
                stmt.setInt(6, produto.getAdministrador().getId());
            } else {
                stmt.setNull(6, java.sql.Types.INTEGER);
            }

            stmt.execute();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir produto: " + e.getMessage());
            return false;
        }
    }

    // Consulta os produtos pertencentes ao administrador informado.
    public List<Produto> listarProdutos(int idAdmin) {
        String sql = "SELECT * FROM Produto WHERE fk_Administrador_IdAdm = ? ORDER BY Nome ASC";
        List<Produto> listaProdutos = new ArrayList<>();
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idAdmin);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idProduto = rs.getInt("IdProduto");
                    String nome = rs.getString("Nome");
                    String descricao = rs.getString("Descricao");
                    int fkCategoria = rs.getInt("fk_Categoria_idCategoria");
                    double valor = rs.getDouble("Valor");
                    byte[] imagem = rs.getBytes("Imagem");
                    Produto produto = new Produto(nome, descricao, idProduto, fkCategoria, valor, imagem);
                    listaProdutos.add(produto);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar produtos: " + e.getMessage());
        }
        return listaProdutos;
    }

    // Atualiza os dados do produto recebido.
    public boolean atualizarProduto(Produto produto) {
        String sql = "UPDATE Produto SET Nome = ?, Descricao = ?, fk_Categoria_idCategoria = ?, Valor = ?, Imagem = ? WHERE IdProduto = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setInt(3, produto.getFk_Categoria_idCategoria());
            stmt.setDouble(4, produto.getValor());
            stmt.setBytes(5, produto.getImagem());
            stmt.setInt(6, produto.getIdProduto());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar produto: " + e.getMessage());
            return false;
        }
    }

    // Remove o produto identificado pelo código informado.
    public boolean excluirProduto(int idProduto) {
        String sql = "DELETE FROM Produto WHERE IdProduto = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idProduto);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir produto: " + e.getMessage());
            return false;
        }
    }
}
