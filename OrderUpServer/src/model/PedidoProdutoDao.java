package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.PedidoProduto;

public class PedidoProdutoDao {

    private Connection conexao;

    public PedidoProdutoDao(Connection conexao) {
        this.conexao = conexao;
    }

    public boolean inserirPedidoProduto(PedidoProduto pedidoProduto) {
        String sql = "INSERT INTO PedidoProduto (Observacao, fk_Produto_IdProduto, fk_Pedido_IdPedido, Quantidade, precoUnitario) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, pedidoProduto.getObservacao());
            stmt.setInt(2, pedidoProduto.getFk_Produto_IdProduto());
            stmt.setInt(3, pedidoProduto.getFk_Pedido_IdPedido());
            stmt.setInt(4, pedidoProduto.getQuantidade());
            stmt.setDouble(5, pedidoProduto.getPrecoUnitario());

            stmt.execute();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir item no pedido: " + e.getMessage());
            return false;
        }
    }

    public List<PedidoProduto> listarPorPedido(int idPedido) {
        String sql = "SELECT * FROM PedidoProduto WHERE fk_Pedido_IdPedido = ?";
        List<PedidoProduto> listaItens = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idPedido);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String observacao = rs.getString("Observacao");
                    int fkProduto = rs.getInt("fk_Produto_IdProduto");
                    int fkPedido = rs.getInt("fk_Pedido_IdPedido");
                    int quantidade = rs.getInt("Quantidade");
                    double precoUnitario = rs.getDouble("precoUnitario");

                    PedidoProduto item = new PedidoProduto(observacao, fkProduto, fkPedido, quantidade, precoUnitario);
                    listaItens.add(item);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar itens do pedido: " + e.getMessage());
        }

        return listaItens;
    }

    public boolean removerPedidoProduto(int idProduto, int idPedido) {
        String sql = "DELETE FROM PedidoProduto WHERE fk_Produto_IdProduto = ? AND fk_Pedido_IdPedido = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idProduto);
            stmt.setInt(2, idPedido);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao remover item do pedido: " + e.getMessage());
            return false;
        }
    }
}