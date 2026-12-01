package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.PedidoProduto;

/**
 * Gerencia os produtos associados a cada pedido, incluindo quantidades, observações e itens adicionais.
 */
public class PedidoProdutoDao {

    private Connection conexao;

    public PedidoProdutoDao(Connection conexao) {
        this.conexao = conexao;
    }

    // Registra um produto como item de um pedido.
    public boolean inserirPedidoProduto(PedidoProduto pedidoProduto) {
        String sql = "INSERT INTO contem (Observacao, fk_Produto_IdProduto, fk_Pedido_IdPedido, Quantidade, precoUnitario) VALUES (?, ?, ?, ?, ?)";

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

    // Retorna os itens associados ao identificador do pedido.
    public List<PedidoProduto> listarPorPedido(int idPedido) {
        String sql = "SELECT * FROM contem WHERE fk_Pedido_IdPedido = ?";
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

    // Retorna os itens do pedido incluindo informações de nome do produto.
    public List<PedidoProduto> listarPorPedidoComNome(int idPedido) {
        String sql = "SELECT pp.Observacao, pp.fk_Produto_IdProduto, pp.fk_Pedido_IdPedido, "
                + "pp.Quantidade, pp.precoUnitario, p.Nome AS NomeProduto "
                + "FROM contem pp "
                + "JOIN Produto p ON pp.fk_Produto_IdProduto = p.IdProduto "
                + "WHERE pp.fk_Pedido_IdPedido = ?";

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
                    String nomeProduto = rs.getString("NomeProduto");

                    listaItens.add(new PedidoProduto(observacao, fkProduto, fkPedido, quantidade, precoUnitario, nomeProduto));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar itens do pedido com nome: " + e.getMessage());
        }

        return listaItens;
    }

    // Remove do pedido o item identificado pelo produto e pelo pedido.
    public boolean removerPedidoProduto(int idProduto, int idPedido) {
        String sql = "DELETE FROM contem WHERE fk_Produto_IdProduto = ? AND fk_Pedido_IdPedido = ?";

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

    // Inclui uma lista de novos itens em um pedido já existente.
    public boolean inserirItensAdicionais(int idPedido, List<PedidoProduto> novosItens) {
        String sql = "INSERT INTO contem (Observacao, fk_Produto_IdProduto, fk_Pedido_IdPedido, Quantidade, precoUnitario) VALUES (?, ?, ?, ?, ?)";
        try {
            for (PedidoProduto item : novosItens) {
                try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                    stmt.setString(1, item.getObservacao() != null ? item.getObservacao() : "");
                    stmt.setInt(2, item.getFk_Produto_IdProduto());
                    stmt.setInt(3, idPedido);
                    stmt.setInt(4, item.getQuantidade());
                    stmt.setDouble(5, item.getPrecoUnitario());
                    stmt.executeUpdate();
                }
            }
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir itens adicionais: " + e.getMessage());
            return false;
        }
    }
}
